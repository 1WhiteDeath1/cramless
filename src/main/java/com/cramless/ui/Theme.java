package com.cramless.ui;

import java.util.prefs.Preferences;
import javafx.scene.Scene;

/** Stores the light/dark preference and selects the current palette. */
final class Theme {
    private static final Preferences PREFS = Preferences.userRoot().node("cramless");
    private static boolean dark;

    /** Course colours, told apart by lightness too; every course is also always labelled by name. */
    private static final String[] LIGHT_COURSES = {"#B84D27", "#7B4F9E", "#1F7A8C", "#4F7A2E", "#A97400", "#8C7B70", "#C25B7A", "#3F6CA8"};
    private static final String[] DARK_COURSES = {"#EE8A5E", "#B48BD6", "#5FB7C6", "#9CC46E", "#F2BE52", "#C7B8AD", "#E58AA6", "#82A9E0"};

    static {
        try {
            dark = PREFS.getBoolean("dark", false);
        } catch (Exception e) {
            dark = false;
        }
    }

    private Theme() {}

    static boolean isDark() { return dark; }

    static String[] courseColors() { return dark ? DARK_COURSES : LIGHT_COURSES; }

    static ThemeStyles.Palette palette() {
        return dark ? ThemeStyles.DARK : ThemeStyles.LIGHT;
    }

    static void apply(Scene scene) {
        if (scene == null) return;
        JavaStyling.install(scene);
        JavaStyling.refresh(scene);
    }

    /** Switches theme, remembers the choice and restyles the scene. */
    static void toggle(Scene scene) {
        dark = !dark;
        try {
            PREFS.putBoolean("dark", dark);
        } catch (Exception ignored) {
            // the choice is just not remembered next time
        }
        apply(scene);
    }
}
