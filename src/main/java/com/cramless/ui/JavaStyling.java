package com.cramless.ui;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import javafx.application.Platform;
import javafx.beans.InvalidationListener;
import javafx.collections.ListChangeListener;
import javafx.css.CssMetaData;
import javafx.css.PseudoClass;
import javafx.css.StyleOrigin;
import javafx.css.Styleable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Control;
import javafx.scene.control.Labeled;
import javafx.scene.control.TextInputControl;
import javafx.scene.effect.Effect;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;
import javafx.scene.shape.StrokeType;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.PopupWindow;
import javafx.stage.Window;

/** Applies the app's theme to JavaFX nodes, including nodes created by control skins. */
final class JavaStyling {
    private static final Object CACHE = new Object();
    private static final Object OVERRIDE = new Object();
    private static final Object INSTALLED = new Object();
    private static final Object OBSERVED = new Object();
    private static final InvalidationListener REQUEST_PULSE = ignored -> Platform.requestNextPulse();
    private static long revision;
    private static boolean watchesPopups;

    private JavaStyling() {}

    static void install(Scene scene) {
        if (scene == null) return;
        if (scene.getProperties().putIfAbsent(INSTALLED, Boolean.TRUE) != null) return;
        scene.addPreLayoutPulseListener(() -> refresh(scene));
        // Skins can create their child nodes during the first layout or when opening a popup.
        scene.addPostLayoutPulseListener(() -> refresh(scene));
        refresh(scene);
        if (!watchesPopups) {
            watchesPopups = true;
            Window.getWindows().addListener((ListChangeListener<Window>) change -> {
                while (change.next()) {
                    for (Window window : change.getAddedSubList()) {
                        if (window instanceof PopupWindow) install(window.getScene());
                    }
                }
            });
        }
    }

    static void refresh(Scene scene) {
        if (scene != null) visit(scene.getRoot(), 0, Theme.palette());
    }

    /** Adds typed, per-node values for cases such as a course-specific colour. */
    @SuppressWarnings("unchecked")
    static void override(Node node, BiConsumer<Style, ThemeStyles.Palette> values) {
        var previous = (BiConsumer<Style, ThemeStyles.Palette>) node.getProperties().get(OVERRIDE);
        node.getProperties().put(OVERRIDE, previous == null ? values : previous.andThen(values));
        node.getProperties().remove(CACHE);
        if (node.getScene() != null) Platform.requestNextPulse();
    }

    private record Snapshot(ThemeStyles.Palette palette, long parentRevision, long revision,
                            List<String> classes, List<PseudoClass> states, int interaction, Object skin) {
        boolean matches(Node node, long parent, ThemeStyles.Palette theme, int currentInteraction, Object currentSkin) {
            return palette == theme && parentRevision == parent && interaction == currentInteraction && skin == currentSkin
                    && classes.equals(node.getStyleClass())
                    && states.size() == node.getPseudoClassStates().size()
                    && node.getPseudoClassStates().containsAll(states);
        }
    }

    @SuppressWarnings("unchecked")
    private static void visit(Node node, long parentRevision, ThemeStyles.Palette palette) {
        if (node.getProperties().putIfAbsent(OBSERVED, Boolean.TRUE) == null) {
            node.getPseudoClassStates().addListener(REQUEST_PULSE);
            node.getStyleClass().addListener(REQUEST_PULSE);
        }
        Snapshot snapshot = (Snapshot) node.getProperties().get(CACHE);
        int interaction = (node.isHover() ? 1 : 0) | (node.isFocused() ? 2 : 0) | (node.isDisabled() ? 4 : 0);
        var skin = node instanceof Control control ? control.getSkin() : null;
        if (snapshot == null || !snapshot.matches(node, parentRevision, palette, interaction, skin)) {
            Style style = new Style();
            Rules.ORDERED.forEach(rule -> rule.apply(node, style, palette));
            var override = (BiConsumer<Style, ThemeStyles.Palette>) node.getProperties().get(OVERRIDE);
            if (override != null) override.accept(style, palette);
            style.apply(node);
            snapshot = new Snapshot(palette, parentRevision, ++revision, List.copyOf(node.getStyleClass()),
                    List.copyOf(node.getPseudoClassStates()), interaction, skin);
            node.getProperties().put(CACHE, snapshot);
        }
        if (node instanceof Parent parent) {
            for (Node child : parent.getChildrenUnmodifiable()) visit(child, snapshot.revision(), palette);
        }
    }

    enum State {
        HOVER, FOCUSED, DISABLED, SELECTED;

        boolean matches(Node node) {
            return switch (this) {
                case HOVER -> node.isHover();
                case FOCUSED -> node.isFocused();
                case DISABLED -> node.isDisabled();
                case SELECTED -> node.getPseudoClassStates().contains(PseudoClass.getPseudoClass("selected"));
            };
        }
    }

    record Selector(int weight, Predicate<Node> matches) {}
    record Rule(Selector selector, BiConsumer<Style, ThemeStyles.Palette> values) {
        void apply(Node node, Style style, ThemeStyles.Palette palette) {
            if (selector.matches().test(node)) values.accept(style, palette);
        }
    }

    private static final class Rules {
        static final List<Rule> ORDERED = ThemeStyles.RULES.stream().flatMap(List::stream)
                .sorted(Comparator.comparingInt(rule -> rule.selector().weight()))
                .toList();
    }

    static List<Rule> rule(BiConsumer<Style, ThemeStyles.Palette> values, Selector... selectors) {
        return Arrays.stream(selectors).map(selector -> new Rule(selector, values)).toList();
    }

    static Selector part(String... classes) {
        return new Selector(classes.length, node -> node.getStyleClass().containsAll(Arrays.asList(classes)));
    }

    static Selector part(String name, State state) {
        return part(name, null, state);
    }

    static Selector part(String name, String variant, State state) {
        Selector classes = variant == null ? part(name) : part(name, variant);
        return new Selector(classes.weight() + 1, node -> classes.matches().test(node) && state.matches(node));
    }

    static Selector childOf(Selector parent, Selector child) {
        return new Selector(parent.weight() + child.weight(), node -> child.matches().test(node)
                && node.getParent() != null && parent.matches().test(node.getParent()));
    }

    static Selector descendantOf(Selector ancestor, Selector child) {
        return new Selector(ancestor.weight() + child.weight(), node -> {
            if (!child.matches().test(node)) return false;
            for (Parent parent = node.getParent(); parent != null; parent = parent.getParent()) {
                if (ancestor.matches().test(parent)) return true;
            }
            return false;
        });
    }

    static BorderStrokeStyle dashed(double dash, double gap) {
        return new BorderStrokeStyle(StrokeType.INSIDE, StrokeLineJoin.MITER, StrokeLineCap.BUTT,
                10, 0, List.of(dash, gap));
    }

    static final class Style {
        Color background, textFill, promptTextFill, selectionFill, selectionTextFill, fill, stroke;
        Color[] borderColors;
        Insets padding;
        CornerRadii backgroundRadii, borderRadii;
        BorderWidths borderWidths;
        BorderStrokeStyle borderStyle;
        Double minHeight, minWidth, prefHeight, prefWidth, maxHeight, maxWidth;
        Double fontSize, graphicTextGap, spacing, opacity;
        String fontFamily;
        FontWeight fontWeight;
        Boolean underline, strikethrough;
        boolean hideArrow, styleEffect;
        Pos alignment;
        Cursor cursor;
        Effect effect;

        void apply(Node node) {
            if (node instanceof Region region) applyRegion(region);
            if (node instanceof Labeled labeled) {
                labeled.setFont(font());
                if (textFill != null) labeled.setTextFill(textFill);
                if (alignment != null) labeled.setAlignment(alignment);
                if (graphicTextGap != null) labeled.setGraphicTextGap(graphicTextGap);
                if (underline != null) labeled.setUnderline(underline);
            } else if (node instanceof TextInputControl input) {
                input.setFont(font());
                setSkinPaint(input, "-fx-text-fill", textFill);
                setSkinPaint(input, "-fx-prompt-text-fill", promptTextFill);
                setSkinPaint(input, "-fx-highlight-fill", selectionFill);
                setSkinPaint(input, "-fx-highlight-text-fill", selectionTextFill);
            } else if (node instanceof Text text) {
                if (fontFamily != null || fontSize != null || fontWeight != null) text.setFont(font());
                if (strikethrough != null) text.setStrikethrough(strikethrough);
            }
            if (node instanceof HBox row) {
                if (spacing != null) row.setSpacing(spacing);
                if (alignment != null) row.setAlignment(alignment);
            }
            if (node instanceof Shape shape) {
                if (fill != null) shape.setFill(fill);
                if (stroke != null) shape.setStroke(stroke);
            }
            if (cursor != null) node.setCursor(cursor);
            if (opacity != null) node.setOpacity(opacity);
            if (styleEffect || effect != null) node.setEffect(effect);
            if (hideArrow) node.setVisible(false);
        }

        private Font font() {
            return Font.font(fontFamily == null ? "Lexend" : fontFamily,
                    fontWeight == null ? FontWeight.NORMAL : fontWeight, fontSize == null ? 14 : fontSize);
        }

        private void applyRegion(Region region) {
            if (background != null) {
                region.setBackground(new Background(new BackgroundFill(background, backgroundRadii, Insets.EMPTY)));
            }
            if (borderWidths != null && borderWidths.equals(BorderWidths.EMPTY)) {
                region.setBorder(Border.EMPTY);
            } else if (borderColors != null) {
                BorderStrokeStyle style = borderStyle == null ? BorderStrokeStyle.SOLID : borderStyle;
                Color top = borderColors[0];
                Color right = borderColors.length == 1 ? top : borderColors[1];
                Color bottom = borderColors.length == 1 ? top : borderColors[2];
                Color left = borderColors.length == 1 ? top : borderColors[3];
                region.setBorder(new Border(new BorderStroke(top, right, bottom, left, style, style, style, style,
                        borderRadii, borderWidths, Insets.EMPTY)));
            }
            if (padding != null) region.setPadding(padding);
            if (minHeight != null) region.setMinHeight(minHeight);
            if (minWidth != null) region.setMinWidth(minWidth);
            if (prefHeight != null) region.setPrefHeight(prefHeight);
            if (prefWidth != null) region.setPrefWidth(prefWidth);
            if (maxHeight != null) region.setMaxHeight(maxHeight);
            if (maxWidth != null) region.setMaxWidth(maxWidth);
        }
    }

    // Text input skins expose these Paint properties through JavaFX metadata rather than public setters.
    @SuppressWarnings("unchecked")
    private static void setSkinPaint(TextInputControl node, String property, Color value) {
        if (value == null) return;
        for (CssMetaData<? extends Styleable, ?> entry : node.getCssMetaData()) {
            if (entry.getProperty().equals(property)) {
                var metadata = (CssMetaData<TextInputControl, Color>) entry;
                if (metadata.isSettable(node)) metadata.getStyleableProperty(node).applyStyle(StyleOrigin.USER, value);
                return;
            }
        }
    }
}
