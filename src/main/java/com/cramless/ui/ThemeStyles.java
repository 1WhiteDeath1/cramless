package com.cramless.ui;

import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.text.FontWeight;

import static com.cramless.ui.JavaStyling.*;

/** CramLess colours, typography and component styles, expressed with JavaFX values. */
final class ThemeStyles {
    private ThemeStyles() {}

    record Palette(Color bg, Color surface, Color sunk, Color hover, Color line, Color line2,
                   Color ink, Color ink2, Color ink3, Color brand, Color brandInk, Color brandSoft, Color onBrand,
                   Color gold, Color goldInk, Color goldSoft, Color olive, Color oliveInk, Color oliveSoft,
                   Color coral, Color coralSoft, Color shade, Color shadow) {}

    static final Palette LIGHT = new Palette(
        Color.web("#EDEDEB") /* bg */,
        Color.web("#FFFFFF") /* surface */,
        Color.web("#F6F6F5") /* sunk */,
        Color.web("#EBEBE9") /* hover */,
        Color.web("#D3D3CF") /* line */,
        Color.web("#B9B9B4") /* line2 */,
        Color.web("#1F1D1B") /* ink */,
        Color.web("#4A4744") /* ink2 */,
        Color.web("#73706B") /* ink3 */,
        Color.web("#B84D27") /* brand */,
        Color.web("#9C3E1C") /* brandInk */,
        Color.web("#F1EFED") /* brandSoft */,
        Color.web("#FFFFFF") /* onBrand */,
        Color.web("#D9961A") /* gold */,
        Color.web("#7A5200") /* goldInk */,
        Color.web("#FAF1DC") /* goldSoft */,
        Color.web("#5E8A3E") /* olive */,
        Color.web("#3F6326") /* oliveInk */,
        Color.web("#E8F0E0") /* oliveSoft */,
        Color.web("#C8402F") /* coral */,
        Color.web("#FBE7E4") /* coralSoft */,
        Color.web("rgba(20, 19, 18, 0.36)") /* shade */,
        Color.web("rgba(0, 0, 0, 0.16)") /* shadow */
    );

    static final Palette DARK = new Palette(
        Color.web("#121211") /* bg */,
        Color.web("#1B1A19") /* surface */,
        Color.web("#222120") /* sunk */,
        Color.web("#2A2927") /* hover */,
        Color.web("#363432") /* line */,
        Color.web("#4C4946") /* line2 */,
        Color.web("#F2F0EE") /* ink */,
        Color.web("#C9C5C1") /* ink2 */,
        Color.web("#9A9590") /* ink3 */,
        Color.web("#EE8A5E") /* brand */,
        Color.web("#F4A27D") /* brandInk */,
        Color.web("#262422") /* brandSoft */,
        Color.web("#1A120E") /* onBrand */,
        Color.web("#F2BE52") /* gold */,
        Color.web("#F4C870") /* goldInk */,
        Color.web("#2E2715") /* goldSoft */,
        Color.web("#9CC46E") /* olive */,
        Color.web("#B1D487") /* oliveInk */,
        Color.web("#1F2A17") /* oliveSoft */,
        Color.web("#EF7461") /* coral */,
        Color.web("#33201C") /* coralSoft */,
        Color.web("rgba(0, 0, 0, 0.6)") /* shade */,
        Color.web("rgba(0, 0, 0, 0.5)") /* shadow */
    );

    static final List<List<Rule>> RULES = List.of(
        rule((s, p) -> {
            s.fontFamily = "Lexend";
            s.fontSize = 14.0;
            s.textFill = p.ink();
            s.background = p.bg();
        }, part("root")),
        rule((s, p) -> {
            s.background = p.bg();
        }, part("app-bg")),
        rule((s, p) -> {
            s.textFill = p.ink();
        }, part("label")),

        // Typography
        rule((s, p) -> {
            s.fontSize = 28.0;
            s.fontWeight = FontWeight.SEMI_BOLD;
            s.textFill = p.ink();
        }, part("h1")),
        rule((s, p) -> {
            s.fontSize = 20.0;
            s.fontWeight = FontWeight.SEMI_BOLD;
            s.textFill = p.ink();
        }, part("h2")),
        rule((s, p) -> {
            s.fontSize = 17.0;
            s.fontWeight = FontWeight.SEMI_BOLD;
            s.textFill = p.ink();
        }, part("h3")),
        rule((s, p) -> {
            s.fontSize = 22.0;
            s.fontWeight = FontWeight.SEMI_BOLD;
            s.textFill = p.ink();
        }, part("focus-title")),
        rule((s, p) -> {
            s.fontSize = 14.0;
            s.textFill = p.ink3();
        }, part("sub")),
        rule((s, p) -> {
            s.fontSize = 13.0;
            s.textFill = p.ink3();
        }, part("meta")),
        rule((s, p) -> {
            s.fontSize = 14.5;
            s.fontWeight = FontWeight.MEDIUM;
            s.textFill = p.ink();
        }, part("t1")),
        rule((s, p) -> {
            s.fontSize = 13.0;
            s.textFill = p.ink3();
        }, part("t2")),
        rule((s, p) -> {
            s.fontSize = 14.0;
            s.textFill = p.ink2();
        }, part("body")),
        rule((s, p) -> {
            s.fontWeight = FontWeight.SEMI_BOLD;
        }, part("strong")),
        rule((s, p) -> {
            s.fontSize = 13.0;
            s.fontWeight = FontWeight.MEDIUM;
            s.textFill = p.ink2();
        }, part("label-sm")),
        rule((s, p) -> {
            s.fontFamily = "Silkscreen";
            s.fontWeight = FontWeight.NORMAL;
            s.textFill = p.ink();
        }, part("num")),
        rule((s, p) -> {
            s.textFill = p.brandInk();
        }, part("num-brand")),
        rule((s, p) -> {
            s.textFill = p.goldInk();
        }, part("num-gold")),
        rule((s, p) -> {
            s.textFill = p.oliveInk();
        }, part("num-ok")),
        rule((s, p) -> {
            s.textFill = p.coral();
        }, part("num-bad")),
        rule((s, p) -> {
            s.textFill = p.ink3();
        }, part("num-muted")),
        rule((s, p) -> {
            s.fontSize = 13.5;
            s.fontWeight = FontWeight.MEDIUM;
            s.textFill = p.ink2();
        }, part("time")),
        rule((s, p) -> {
            s.fontSize = 12.5;
            s.textFill = p.coral();
        }, part("err")),
        rule((s, p) -> {
            s.fontSize = 12.5;
            s.textFill = p.ink3();
        }, part("hint")),
        rule((s, p) -> {
            s.fontSize = 12.5;
            s.textFill = p.goldInk();
        }, part("hint-warn")),
        rule((s, p) -> {
            s.strikethrough = true;
            s.textFill = p.ink3();
        }, part("strike")),
        rule((s, p) -> {
            s.fontFamily = "Silkscreen";
            s.fontWeight = FontWeight.BOLD;
            s.textFill = p.ink();
        }, part("wordmark")),
        rule((s, p) -> {
            s.fontFamily = "Silkscreen";
            s.fontWeight = FontWeight.BOLD;
            s.textFill = p.brand();
        }, part("wordmark-accent")),

        // Page layout and scrolling
        rule((s, p) -> {
            s.borderColors = new Color[] {Color.TRANSPARENT, Color.TRANSPARENT, p.line(), Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(0, 0, 1, 0);
            s.padding = new Insets(0, 0, 24, 0);
        }, part("page-head")),
        rule((s, p) -> {
            s.background = Color.TRANSPARENT;
            s.padding = new Insets(0);
        }, part("scroll-pane"), childOf(part("scroll-pane"), part("viewport"))),
        rule((s, p) -> {
            s.borderWidths = new BorderWidths(0);
        }, part("scroll-pane")),
        rule((s, p) -> {
            s.background = Color.TRANSPARENT;
        }, part("scroll-bar")),
        rule((s, p) -> {
            s.background = p.line2();
            s.backgroundRadii = new CornerRadii(4);
        }, descendantOf(part("scroll-bar"), part("thumb"))),
        rule((s, p) -> {
            s.padding = new Insets(0);
            s.prefHeight = 0.0;
            s.prefWidth = 0.0;
        }, descendantOf(part("scroll-bar"), part("increment-button")), descendantOf(part("scroll-bar"), part("decrement-button"))),
        rule((s, p) -> {
            s.hideArrow = true;
            s.padding = new Insets(0);
        }, descendantOf(part("scroll-bar"), part("increment-arrow")), descendantOf(part("scroll-bar"), part("decrement-arrow"))),

        // Panels and rows
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line()};
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(8);
            s.borderRadii = new CornerRadii(8);
        }, part("card")),
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line()};
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(8);
            s.borderRadii = new CornerRadii(8);
        }, part("sec")),
        rule((s, p) -> {
            s.background = p.sunk();
            s.backgroundRadii = new CornerRadii(8, 8, 0, 0, false);
            s.borderColors = new Color[] {Color.TRANSPARENT, Color.TRANSPARENT, p.line(), Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(0, 0, 1, 0);
            s.padding = new Insets(0, 20, 0, 20);
            s.minHeight = 46.0;
            s.prefHeight = 46.0;
        }, part("sec-head")),
        rule((s, p) -> {
            s.fontSize = 13.0;
            s.fontWeight = FontWeight.SEMI_BOLD;
            s.textFill = p.ink2();
        }, part("sec-title")),
        rule((s, p) -> {
            s.background = p.sunk();
        }, part("sunk")),
        rule((s, p) -> {
            s.background = p.sunk();
            s.borderColors = new Color[] {Color.TRANSPARENT, Color.TRANSPARENT, Color.TRANSPARENT, p.line()};
            s.borderWidths = new BorderWidths(0, 0, 0, 1);
            s.backgroundRadii = new CornerRadii(0, 8, 8, 0, false);
        }, part("side-panel")),
        rule((s, p) -> {
            s.background = p.sunk();
            s.borderColors = new Color[] {p.line(), Color.TRANSPARENT, Color.TRANSPARENT, Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(1, 0, 0, 0);
        }, part("sunk-strip")),
        rule((s, p) -> {
            s.padding = new Insets(12, 20, 12, 20);
            s.minHeight = 58.0;
            s.background = Color.TRANSPARENT;
            s.alignment = Pos.CENTER_LEFT;
        }, part("row-item")),
        rule((s, p) -> {
            s.borderColors = new Color[] {p.line(), Color.TRANSPARENT, Color.TRANSPARENT, Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(1, 0, 0, 0);
        }, part("row-item", "divided")),
        rule((s, p) -> {
            s.cursor = Cursor.HAND;
        }, part("row-item", "clickable")),
        rule((s, p) -> {
            s.background = p.hover();
        }, part("row-item", "clickable", State.HOVER)),
        rule((s, p) -> {
            s.background = p.brandSoft();
            s.borderColors = new Color[] {Color.TRANSPARENT, Color.TRANSPARENT, Color.TRANSPARENT, p.brand()};
            s.borderWidths = new BorderWidths(0, 0, 0, 3);
        }, part("row-item", "current")),
        rule((s, p) -> {
            s.borderColors = new Color[] {p.line(), Color.TRANSPARENT, Color.TRANSPARENT, p.brand()};
            s.borderWidths = new BorderWidths(1, 0, 0, 3);
        }, part("row-item", "current", "divided")),
        rule((s, p) -> {
            s.background = p.coralSoft();
        }, part("row-item", "danger-row")),
        rule((s, p) -> {
            s.padding = new Insets(8, 20, 8, 20);
            s.borderColors = new Color[] {Color.TRANSPARENT, Color.TRANSPARENT, p.line(), Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(0, 0, 1, 0);
        }, part("thead")),
        rule((s, p) -> {
            s.fontSize = 12.0;
            s.textFill = p.ink3();
        }, descendantOf(part("thead"), part("label"))),
        rule((s, p) -> {
            s.padding = new Insets(14, 18, 14, 18);
            s.borderColors = new Color[] {Color.TRANSPARENT, Color.TRANSPARENT, Color.TRANSPARENT, p.line()};
            s.borderWidths = new BorderWidths(0, 0, 0, 1);
        }, part("kv-cell")),
        rule((s, p) -> {
            s.borderWidths = new BorderWidths(0);
        }, part("kv-cell", "first")),
        rule((s, p) -> {
            s.padding = new Insets(11, 0, 11, 0);
            s.borderColors = new Color[] {p.line(), Color.TRANSPARENT, Color.TRANSPARENT, Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(1, 0, 0, 0);
        }, part("dl-row")),
        rule((s, p) -> {
            s.borderWidths = new BorderWidths(0);
        }, part("dl-row", "first")),
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line2()};
            s.borderStyle = dashed(6, 4);
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(8);
            s.borderRadii = new CornerRadii(8);
            s.padding = new Insets(40, 24, 40, 24);
        }, part("empty")),

        // Buttons and icons
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line2()};
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(6);
            s.borderRadii = new CornerRadii(6);
            s.textFill = p.ink();
            s.fontSize = 14.0;
            s.fontWeight = FontWeight.MEDIUM;
            s.padding = new Insets(0, 16, 0, 16);
            s.minHeight = 40.0;
            s.prefHeight = 40.0;
            s.cursor = Cursor.HAND;
            s.graphicTextGap = 8.0;
            s.opacity = 1.0;
        }, part("btn")),
        rule((s, p) -> {
            s.background = p.hover();
        }, part("btn", State.HOVER)),
        rule((s, p) -> {
            s.borderColors = new Color[] {p.brand()};
        }, part("btn", State.FOCUSED)),
        rule((s, p) -> {
            s.background = p.brand();
            s.borderColors = new Color[] {p.brand()};
            s.textFill = p.onBrand();
        }, part("btn", "primary")),
        rule((s, p) -> {
            s.opacity = 0.92;
        }, part("btn", "primary", State.HOVER)),
        rule((s, p) -> {
            s.stroke = p.onBrand();
        }, descendantOf(part("btn", "primary"), part("icon"))),
        rule((s, p) -> {
            s.background = Color.TRANSPARENT;
            s.borderColors = new Color[] {Color.TRANSPARENT};
            s.textFill = p.ink2();
        }, part("btn", "quiet")),
        rule((s, p) -> {
            s.background = p.hover();
        }, part("btn", "quiet", State.HOVER)),
        rule((s, p) -> {
            s.background = p.coral();
            s.borderColors = new Color[] {p.coral()};
            s.textFill = Color.web("#FFFFFF");
        }, part("btn", "danger")),
        rule((s, p) -> {
            s.minHeight = 44.0;
            s.prefHeight = 44.0;
            s.padding = new Insets(0, 20, 0, 20);
        }, part("btn", "lg")),
        rule((s, p) -> {
            s.minHeight = 32.0;
            s.prefHeight = 32.0;
            s.padding = new Insets(0, 12, 0, 12);
            s.fontSize = 13.0;
        }, part("btn", "sm")),
        rule((s, p) -> {
            s.opacity = 0.45;
        }, part("btn", State.DISABLED)),
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line2()};
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(6);
            s.borderRadii = new CornerRadii(6);
            s.minWidth = 40.0;
            s.minHeight = 40.0;
            s.prefWidth = 40.0;
            s.prefHeight = 40.0;
            s.maxWidth = 40.0;
            s.maxHeight = 40.0;
            s.padding = new Insets(0);
            s.cursor = Cursor.HAND;
        }, part("ib")),
        rule((s, p) -> {
            s.background = p.hover();
        }, part("ib", State.HOVER)),
        rule((s, p) -> {
            s.background = Color.TRANSPARENT;
            s.borderColors = new Color[] {Color.TRANSPARENT};
        }, part("ib", "quiet")),
        rule((s, p) -> {
            s.background = p.hover();
        }, part("ib", "quiet", State.HOVER)),
        rule((s, p) -> {
            s.stroke = p.ink2();
        }, part("icon")),
        rule((s, p) -> {
            s.stroke = p.ink3();
        }, part("icon", "muted")),
        rule((s, p) -> {
            s.stroke = p.brand();
        }, part("icon", "brand")),
        rule((s, p) -> {
            s.stroke = p.coral();
        }, part("icon", "bad")),
        rule((s, p) -> {
            s.stroke = p.oliveInk();
        }, part("icon", "ok")),
        rule((s, p) -> {
            s.textFill = p.brandInk();
            s.cursor = Cursor.HAND;
            s.fontSize = 13.5;
            s.underline = false;
        }, part("link")),
        rule((s, p) -> {
            s.underline = true;
        }, part("link", State.HOVER)),
        rule((s, p) -> {
            s.background = Color.TRANSPARENT;
            s.borderWidths = new BorderWidths(0);
            s.textFill = p.ink2();
            s.fontSize = 13.5;
            s.fontWeight = FontWeight.MEDIUM;
            s.padding = new Insets(0, 20, 0, 20);
            s.minHeight = 48.0;
            s.cursor = Cursor.HAND;
            s.graphicTextGap = 8.0;
        }, part("disclose")),
        rule((s, p) -> {
            s.background = p.hover();
        }, part("disclose", State.HOVER)),

        // Badges and progress indicators
        rule((s, p) -> {
            s.background = p.sunk();
            s.textFill = p.ink2();
            s.backgroundRadii = new CornerRadii(4);
            s.padding = new Insets(2, 8, 2, 8);
            s.fontSize = 12.0;
            s.fontWeight = FontWeight.MEDIUM;
        }, part("badge")),
        rule((s, p) -> {
            s.background = p.oliveSoft();
            s.textFill = p.oliveInk();
        }, part("badge", "ok")),
        rule((s, p) -> {
            s.background = p.goldSoft();
            s.textFill = p.goldInk();
        }, part("badge", "warn")),
        rule((s, p) -> {
            s.background = p.coralSoft();
            s.textFill = p.coral();
        }, part("badge", "bad")),
        rule((s, p) -> {
            s.background = Color.TRANSPARENT;
            s.borderColors = new Color[] {p.brand()};
            s.borderWidths = new BorderWidths(1);
            s.borderRadii = new CornerRadii(4);
            s.textFill = p.brandInk();
        }, part("badge", "brand")),
        rule((s, p) -> {
            s.background = p.line2();
            s.minHeight = 8.0;
            s.prefHeight = 8.0;
        }, part("bar-cell")),
        rule((s, p) -> {
            s.background = p.olive();
        }, part("bar-cell", "on-ok")),
        rule((s, p) -> {
            s.background = p.brand();
        }, part("bar-cell", "on-brand")),
        rule((s, p) -> {
            s.background = p.gold();
        }, part("bar-cell", "on-gold")),
        rule((s, p) -> {
            s.background = p.coral();
        }, part("bar-cell", "on-bad")),
        rule((s, p) -> {
            s.background = p.ink();
        }, part("pace-mark")),

        // Segmented controls
        rule((s, p) -> {
            s.background = p.hover();
            s.borderColors = new Color[] {p.line()};
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(6);
            s.borderRadii = new CornerRadii(6);
            s.padding = new Insets(3);
            s.spacing = 2.0;
        }, part("seg")),
        rule((s, p) -> {
            s.background = Color.TRANSPARENT;
            s.backgroundRadii = new CornerRadii(4);
            s.borderWidths = new BorderWidths(0);
            s.textFill = p.ink2();
            s.fontSize = 13.5;
            s.fontWeight = FontWeight.MEDIUM;
            s.padding = new Insets(0, 14, 0, 14);
            s.minHeight = 34.0;
            s.prefHeight = 34.0;
            s.cursor = Cursor.HAND;
        }, part("seg-btn")),
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line2()};
            s.borderWidths = new BorderWidths(1);
            s.borderRadii = new CornerRadii(4);
            s.textFill = p.ink();
        }, part("seg-btn", "on")),

        // Form controls
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line2()};
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(6);
            s.borderRadii = new CornerRadii(6);
            s.textFill = p.ink();
            s.fontSize = 14.0;
            s.promptTextFill = p.ink3();
        }, part("text-field"), part("password-field"), part("text-area"), part("combo-box"), part("date-picker"), part("spinner")),
        rule((s, p) -> {
            s.minHeight = 40.0;
            s.prefHeight = 40.0;
            s.padding = new Insets(0, 12, 0, 12);
        }, part("text-field"), part("password-field")),
        rule((s, p) -> {
            s.borderColors = new Color[] {p.brand()};
        }, part("text-field", State.FOCUSED), part("password-field", State.FOCUSED), part("text-area", State.FOCUSED), part("combo-box", State.FOCUSED), part("date-picker", State.FOCUSED)),
        rule((s, p) -> {
            s.borderColors = new Color[] {p.coral()};
        }, part("text-field", "invalid"), part("password-field", "invalid"), part("combo-box", "invalid"), part("date-picker", "invalid"), part("text-area", "invalid")),
        rule((s, p) -> {
            s.background = p.surface();
            s.backgroundRadii = new CornerRadii(6);
            s.padding = new Insets(8, 10, 8, 10);
        }, descendantOf(part("text-area"), part("content"))),
        rule((s, p) -> {
            s.fontSize = 13.5;
        }, part("text-area")),
        rule((s, p) -> {
            s.minHeight = 40.0;
            s.prefHeight = 40.0;
        }, part("combo-box")),
        rule((s, p) -> {
            s.textFill = p.ink();
            s.background = Color.TRANSPARENT;
            s.padding = new Insets(0, 4, 0, 8);
        }, descendantOf(part("combo-box"), part("list-cell"))),
        rule((s, p) -> {
            s.background = p.ink3();
        }, descendantOf(part("combo-box"), part("arrow")), descendantOf(part("date-picker"), part("arrow"))),
        rule((s, p) -> {
            s.background = Color.TRANSPARENT;
        }, descendantOf(part("combo-box"), part("arrow-button")), descendantOf(part("date-picker"), part("arrow-button"))),
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line2()};
            s.borderRadii = new CornerRadii(6);
            s.backgroundRadii = new CornerRadii(6);
        }, descendantOf(part("combo-box-popup"), part("list-view"))),
        rule((s, p) -> {
            s.background = p.surface();
            s.textFill = p.ink();
            s.padding = new Insets(8, 12, 8, 12);
        }, descendantOf(part("combo-box-popup"), part("list-cell"))),
        rule((s, p) -> {
            s.background = p.hover();
        }, descendantOf(part("combo-box-popup"), part("list-cell", State.HOVER)), descendantOf(part("combo-box-popup"), part("list-cell", State.SELECTED))),
        rule((s, p) -> {
            s.minHeight = 40.0;
            s.prefHeight = 40.0;
        }, part("date-picker")),
        rule((s, p) -> {
            s.background = Color.TRANSPARENT;
            s.borderWidths = new BorderWidths(0);
        }, childOf(part("date-picker"), part("text-field"))),
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line2()};
        }, part("date-picker-popup")),
        rule((s, p) -> {
            s.background = p.sunk();
        }, descendantOf(part("date-picker-popup"), part("month-year-pane"))),
        rule((s, p) -> {
            s.textFill = p.ink();
        }, descendantOf(part("date-picker-popup"), part("label")), descendantOf(part("date-picker-popup"), part("spinner-label"))),
        rule((s, p) -> {
            s.background = p.surface();
            s.textFill = p.ink();
        }, descendantOf(part("date-picker-popup"), part("day-cell"))),
        rule((s, p) -> {
            s.background = p.brand();
            s.textFill = p.onBrand();
        }, descendantOf(part("date-picker-popup"), part("day-cell", State.HOVER)), descendantOf(part("date-picker-popup"), part("selected"))),
        rule((s, p) -> {
            s.textFill = p.ink3();
        }, descendantOf(part("date-picker-popup"), part("previous-month")), descendantOf(part("date-picker-popup"), part("next-month"))),
        rule((s, p) -> {
            s.background = p.surface();
            s.textFill = p.ink3();
        }, descendantOf(part("date-picker-popup"), part("day-name-cell"))),
        rule((s, p) -> {
            s.textFill = p.ink2();
            s.fontSize = 13.5;
            s.cursor = Cursor.HAND;
        }, part("check-box")),
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line2()};
            s.borderRadii = new CornerRadii(4);
            s.backgroundRadii = new CornerRadii(4);
        }, descendantOf(part("check-box"), part("box"))),
        rule((s, p) -> {
            s.background = p.brand();
            s.borderColors = new Color[] {p.brand()};
        }, descendantOf(part("check-box", State.SELECTED), part("box"))),
        rule((s, p) -> {
            s.background = p.onBrand();
        }, descendantOf(part("check-box", State.SELECTED), part("mark"))),
        rule((s, p) -> {
            s.background = p.ink();
            s.textFill = p.bg();
            s.fontSize = 12.5;
            s.backgroundRadii = new CornerRadii(4);
            s.padding = new Insets(6, 8, 6, 8);
        }, part("tooltip")),

        // Alerts
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line()};
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(6);
            s.borderRadii = new CornerRadii(6);
            s.padding = new Insets(12, 16, 12, 16);
        }, part("alert")),
        rule((s, p) -> {
            s.background = p.goldSoft();
            s.borderColors = new Color[] {p.gold().interpolate(Color.WHITE, 0.4)};
        }, part("alert", "warn")),
        rule((s, p) -> {
            s.background = p.coralSoft();
            s.borderColors = new Color[] {p.coral().interpolate(Color.WHITE, 0.45)};
        }, part("alert", "bad")),
        rule((s, p) -> {
            s.background = p.oliveSoft();
            s.borderColors = new Color[] {p.olive().interpolate(Color.WHITE, 0.45)};
        }, part("alert", "ok")),
        rule((s, p) -> {
            s.fontSize = 13.5;
        }, descendantOf(part("alert"), part("label"))),
        rule((s, p) -> {
            s.textFill = p.oliveInk();
        }, descendantOf(part("alert", "ok"), part("label"))),

        // Overlays
        rule((s, p) -> {
            s.background = p.shade();
        }, part("shade")),
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {Color.TRANSPARENT, Color.TRANSPARENT, Color.TRANSPARENT, p.line()};
            s.borderWidths = new BorderWidths(0, 0, 0, 1);
            s.effect = new DropShadow(BlurType.GAUSSIAN, p.shadow(), 40, 0, -8, 0);
        }, part("drawer")),
        rule((s, p) -> {
            s.background = p.sunk();
            s.borderColors = new Color[] {Color.TRANSPARENT, Color.TRANSPARENT, p.line(), Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(0, 0, 1, 0);
            s.padding = new Insets(18, 24, 18, 24);
        }, part("panel-head")),
        rule((s, p) -> {
            s.background = p.sunk();
            s.borderColors = new Color[] {p.line(), Color.TRANSPARENT, Color.TRANSPARENT, Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(1, 0, 0, 0);
            s.padding = new Insets(14, 24, 14, 24);
        }, part("panel-foot")),
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line()};
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(8);
            s.borderRadii = new CornerRadii(8);
            s.effect = new DropShadow(BlurType.GAUSSIAN, p.shadow(), 50, 0, 0, 16);
        }, part("dialog-card")),
        rule((s, p) -> {
            s.backgroundRadii = new CornerRadii(8, 8, 0, 0, false);
        }, descendantOf(part("dialog-card"), part("panel-head"))),
        rule((s, p) -> {
            s.backgroundRadii = new CornerRadii(0, 0, 8, 8, false);
        }, descendantOf(part("dialog-card"), part("panel-foot"))),
        rule((s, p) -> {
            s.background = p.ink();
            s.backgroundRadii = new CornerRadii(6);
            s.padding = new Insets(8, 8, 8, 16);
            s.effect = new DropShadow(BlurType.GAUSSIAN, p.shadow(), 24, 0, 0, 8);
        }, part("toast")),
        rule((s, p) -> {
            s.textFill = p.bg();
            s.fontSize = 13.5;
        }, descendantOf(part("toast"), part("label"))),
        rule((s, p) -> {
            s.background = Color.TRANSPARENT;
            s.borderColors = new Color[] {p.bg().interpolate(Color.BLACK, 0.3)};
            s.textFill = p.bg();
            s.minHeight = 32.0;
            s.prefHeight = 32.0;
            s.padding = new Insets(0, 12, 0, 12);
        }, descendantOf(part("toast"), part("btn"))),

        // Sidebar
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {Color.TRANSPARENT, p.line(), Color.TRANSPARENT, Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(0, 1, 0, 0);
        }, part("sidebar")),
        rule((s, p) -> {
            s.background = Color.TRANSPARENT;
            s.backgroundRadii = new CornerRadii(6);
            s.borderWidths = new BorderWidths(0);
            s.textFill = p.ink2();
            s.fontSize = 14.0;
            s.fontWeight = FontWeight.MEDIUM;
            s.minHeight = 38.0;
            s.prefHeight = 38.0;
            s.padding = new Insets(0, 10, 0, 10);
            s.cursor = Cursor.HAND;
            s.alignment = Pos.CENTER_LEFT;
            s.graphicTextGap = 12.0;
        }, part("nav-item")),
        rule((s, p) -> {
            s.background = p.hover();
        }, part("nav-item", State.HOVER)),
        rule((s, p) -> {
            s.background = p.brandSoft();
            s.textFill = p.brandInk();
            s.fontWeight = FontWeight.SEMI_BOLD;
            s.borderColors = new Color[] {Color.TRANSPARENT, Color.TRANSPARENT, Color.TRANSPARENT, p.brand()};
            s.borderWidths = new BorderWidths(0, 0, 0, 3);
            s.borderRadii = new CornerRadii(0);
        }, part("nav-item", "active")),
        rule((s, p) -> {
            s.stroke = p.brandInk();
        }, descendantOf(part("nav-item", "active"), part("icon"))),
        rule((s, p) -> {
            s.fontSize = 12.0;
            s.fontWeight = FontWeight.MEDIUM;
            s.textFill = p.ink3();
            s.padding = new Insets(14, 10, 6, 10);
        }, part("nav-group")),
        rule((s, p) -> {
            s.background = p.line();
            s.minHeight = 1.0;
            s.prefHeight = 1.0;
            s.maxHeight = 1.0;
        }, part("nav-rule")),
        rule((s, p) -> {
            s.background = p.sunk();
            s.borderColors = new Color[] {p.line()};
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(6);
            s.borderRadii = new CornerRadii(6);
            s.padding = new Insets(8, 10, 8, 10);
        }, part("reward-tile")),
        rule((s, p) -> {
            s.padding = new Insets(6, 2, 6, 2);
        }, part("reward-tile", "compact")),
        rule((s, p) -> {
            s.borderColors = new Color[] {p.line(), Color.TRANSPARENT, Color.TRANSPARENT, Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(1, 0, 0, 0);
            s.padding = new Insets(12, 4, 0, 4);
        }, part("user-row")),
        rule((s, p) -> {
            s.background = p.brand();
            s.backgroundRadii = new CornerRadii(6);
        }, part("avatar")),
        rule((s, p) -> {
            s.textFill = p.onBrand();
            s.fontWeight = FontWeight.SEMI_BOLD;
            s.fontSize = 12.5;
        }, descendantOf(part("avatar"), part("label"))),
        rule((s, p) -> {
            s.background = p.sunk();
        }, part("avatar", "other")),
        rule((s, p) -> {
            s.textFill = p.ink2();
        }, descendantOf(part("avatar", "other"), part("label"))),

        // Calendar and wizard steps
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line()};
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(6);
            s.borderRadii = new CornerRadii(6);
            s.padding = new Insets(10, 0, 10, 0);
            s.cursor = Cursor.HAND;
        }, part("day-btn")),
        rule((s, p) -> {
            s.background = p.hover();
        }, part("day-btn", State.HOVER)),
        rule((s, p) -> {
            s.background = p.ink();
            s.borderColors = new Color[] {p.ink()};
        }, part("day-btn", "on")),
        rule((s, p) -> {
            s.textFill = p.bg();
        }, descendantOf(part("day-btn", "on"), part("label"))),
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line()};
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(8);
            s.borderRadii = new CornerRadii(8);
        }, part("cal")),
        rule((s, p) -> {
            s.borderColors = new Color[] {Color.TRANSPARENT, Color.TRANSPARENT, Color.TRANSPARENT, p.line()};
            s.borderWidths = new BorderWidths(0, 0, 0, 1);
        }, part("cal-col")),
        rule((s, p) -> {
            s.borderWidths = new BorderWidths(0);
        }, part("cal-col", "first")),
        rule((s, p) -> {
            s.background = p.sunk();
            s.borderColors = new Color[] {Color.TRANSPARENT, Color.TRANSPARENT, p.line(), Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(0, 0, 1, 0);
            s.padding = new Insets(12, 12, 10, 12);
        }, part("cal-head")),
        rule((s, p) -> {
            s.borderColors = new Color[] {Color.TRANSPARENT, Color.TRANSPARENT, p.brand(), Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(0, 0, 2, 0);
        }, part("cal-head", "today")),
        rule((s, p) -> {
            s.textFill = p.brandInk();
        }, descendantOf(part("cal-head", "today"), part("day-num"))),
        rule((s, p) -> {
            s.fontSize = 14.0;
            s.fontWeight = FontWeight.SEMI_BOLD;
            s.textFill = p.ink();
        }, part("day-num")),
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {p.line()};
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(4);
            s.borderRadii = new CornerRadii(4);
            s.padding = new Insets(8, 8, 8, 10);
            s.cursor = Cursor.HAND;
        }, part("blk")),
        rule((s, p) -> {
            s.background = p.hover();
        }, part("blk", State.HOVER)),
        rule((s, p) -> {
            s.background = p.sunk();
            s.backgroundRadii = new CornerRadii(4);
            s.minWidth = 24.0;
            s.minHeight = 24.0;
            s.maxWidth = 24.0;
            s.maxHeight = 24.0;
        }, part("step-num")),
        rule((s, p) -> {
            s.fontFamily = "Silkscreen";
            s.fontSize = 12.0;
            s.textFill = p.ink3();
        }, descendantOf(part("step-num"), part("label"))),
        rule((s, p) -> {
            s.background = p.brand();
        }, part("step-num", "current")),
        rule((s, p) -> {
            s.textFill = p.onBrand();
        }, descendantOf(part("step-num", "current"), part("label"))),
        rule((s, p) -> {
            s.background = p.oliveSoft();
        }, part("step-num", "done")),
        rule((s, p) -> {
            s.textFill = p.oliveInk();
        }, descendantOf(part("step-num", "done"), part("label"))),
        rule((s, p) -> {
            s.fontSize = 13.5;
            s.fontWeight = FontWeight.MEDIUM;
            s.textFill = p.ink3();
        }, part("step-label")),
        rule((s, p) -> {
            s.textFill = p.ink();
        }, part("step-label", "current")),
        rule((s, p) -> {
            s.textFill = p.ink2();
        }, part("step-label", "done")),
        rule((s, p) -> {
            s.background = p.line2();
            s.minHeight = 1.0;
            s.prefHeight = 1.0;
            s.maxHeight = 1.0;
        }, part("step-line")),

        // Charts
        rule((s, p) -> {
            s.background = Color.TRANSPARENT;
        }, part("chart-area")),
        rule((s, p) -> {
            s.stroke = p.line();
        }, part("grid-line")),
        rule((s, p) -> {
            s.fill = p.ink3();
            s.fontSize = 11.5;
        }, part("axis-text")),
        rule((s, p) -> {
            s.fill = p.ink3();
            s.fontSize = 12.0;
        }, part("axis-title")),
        rule((s, p) -> {
            s.cursor = Cursor.HAND;
        }, part("point-hit")),

        // Sign-in and utility controls
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {Color.TRANSPARENT, p.line(), Color.TRANSPARENT, Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(0, 1, 0, 0);
        }, part("brand-panel")),
        rule((s, p) -> {
            s.background = p.sunk();
            s.borderColors = new Color[] {p.line()};
            s.borderWidths = new BorderWidths(1);
            s.backgroundRadii = new CornerRadii(6);
            s.borderRadii = new CornerRadii(6);
        }, part("feat-icon")),
        rule((s, p) -> {
            s.stroke = p.brandInk();
        }, descendantOf(part("feat-icon"), part("icon"))),
        rule((s, p) -> {
            s.padding = new Insets(14, 0, 14, 0);
            s.borderColors = new Color[] {p.line(), Color.TRANSPARENT, Color.TRANSPARENT, Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(1, 0, 0, 0);
        }, part("feat-row")),
        rule((s, p) -> {
            s.borderWidths = new BorderWidths(0);
        }, part("feat-row", "first")),
        rule((s, p) -> {
            s.fill = p.ink();
            s.fontSize = 13.5;
        }, part("alert-text")),
        rule((s, p) -> {
            s.fontWeight = FontWeight.SEMI_BOLD;
        }, part("alert-bold")),
        rule((s, p) -> {
            s.fill = p.oliveInk();
        }, descendantOf(part("alert", "ok"), part("alert-text"))),
        rule((s, p) -> {
            s.background = p.line2();
            s.backgroundRadii = new CornerRadii(3);
            s.prefHeight = 4.0;
        }, descendantOf(part("slider"), part("track"))),
        rule((s, p) -> {
            s.background = p.brand();
            s.backgroundRadii = new CornerRadii(8);
            s.padding = new Insets(7);
            s.styleEffect = true;
        }, descendantOf(part("slider"), part("thumb"))),
        rule((s, p) -> {
            s.effect = new DropShadow(BlurType.GAUSSIAN, p.brandSoft(), 6, 0.6, 0, 0);
        }, descendantOf(part("slider", State.FOCUSED), part("thumb"))),
        rule((s, p) -> {
            s.background = p.surface();
            s.borderColors = new Color[] {Color.TRANSPARENT, p.line(), Color.TRANSPARENT, Color.TRANSPARENT};
            s.borderWidths = new BorderWidths(0, 1, 0, 0);
        }, part("sidebar-scroll")),
        rule((s, p) -> {
            s.background = p.surface();
        }, childOf(part("sidebar-scroll"), part("viewport"))),
        rule((s, p) -> {
            s.borderWidths = new BorderWidths(0);
        }, descendantOf(part("sidebar-scroll"), part("sidebar"))),
        rule((s, p) -> {
            s.selectionFill = p.brand();
            s.selectionTextFill = p.onBrand();
        }, part("text-input")),
        rule((s, p) -> {
            s.minWidth = 32.0;
            s.minHeight = 32.0;
            s.prefWidth = 32.0;
            s.prefHeight = 32.0;
        }, part("ib", "compact-icon")),
        rule((s, p) -> {
            s.padding = Insets.EMPTY;
            s.alignment = Pos.CENTER;
        }, part("nav-item", "compact-nav")),
        rule((s, p) -> s.strikethrough = true, descendantOf(part("strike"), part("text")))
    );
}
