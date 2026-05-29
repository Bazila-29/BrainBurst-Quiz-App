package ui;

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

public class ThemeManager {
    public enum ThemeType {
        CYBERPUNK("Cyberpunk (Dark)"),
        OCEAN_BREEZE("Ocean Breeze (Light)"),
        FOREST_EMERALD("Forest Emerald (Nature)"),
        SUNSET_CRIMSON("Sunset Crimson (Warm)");

        private final String displayName;

        ThemeType(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    private static ThemeType currentTheme = ThemeType.CYBERPUNK;
    private static final List<ThemeChangeListener> listeners = new ArrayList<>();

    public interface ThemeChangeListener {
        void onThemeChanged(ThemeType newTheme);
    }

    public static void registerListener(ThemeChangeListener listener) {
        listeners.add(listener);
    }

    public static void unregisterListener(ThemeChangeListener listener) {
        listeners.remove(listener);
    }

    public static ThemeType getCurrentTheme() {
        return currentTheme;
    }

    public static void cycleTheme() {
        ThemeType[] values = ThemeType.values();
        int nextIndex = (currentTheme.ordinal() + 1) % values.length;
        setTheme(values[nextIndex]);
    }

    public static void setTheme(ThemeType theme) {
        currentTheme = theme;
        for (ThemeChangeListener listener : listeners) {
            listener.onThemeChanged(currentTheme);
        }
    }

    // --- Color Declarations ---

    public static Color getBackgroundStart() {
        switch (currentTheme) {
            case OCEAN_BREEZE: return new Color(230, 242, 245);
            case FOREST_EMERALD: return new Color(18, 38, 32);
            case SUNSET_CRIMSON: return new Color(46, 12, 18);
            case CYBERPUNK:
            default: return new Color(10, 8, 22);
        }
    }

    public static Color getBackgroundEnd() {
        switch (currentTheme) {
            case OCEAN_BREEZE: return new Color(195, 225, 235);
            case FOREST_EMERALD: return new Color(42, 74, 60);
            case SUNSET_CRIMSON: return new Color(92, 26, 36);
            case CYBERPUNK:
            default: return new Color(24, 16, 46);
        }
    }

    public static Color getPanelBg() {
        switch (currentTheme) {
            case OCEAN_BREEZE: return new Color(255, 255, 255, 180);
            case FOREST_EMERALD: return new Color(28, 52, 43, 195);
            case SUNSET_CRIMSON: return new Color(68, 20, 28, 195);
            case CYBERPUNK:
            default: return new Color(20, 16, 38, 185);
        }
    }

    public static Color getPanelBorder() {
        switch (currentTheme) {
            case OCEAN_BREEZE: return new Color(0, 150, 166, 40);
            case FOREST_EMERALD: return new Color(200, 160, 80, 50);
            case SUNSET_CRIMSON: return new Color(255, 150, 100, 50);
            case CYBERPUNK:
            default: return new Color(255, 255, 255, 30);
        }
    }

    public static Color getTextPrimary() {
        switch (currentTheme) {
            case OCEAN_BREEZE: return new Color(20, 35, 45);
            case FOREST_EMERALD: return new Color(240, 245, 240);
            case SUNSET_CRIMSON: return new Color(255, 245, 240);
            case CYBERPUNK:
            default: return new Color(245, 242, 255);
        }
    }

    public static Color getTextSecondary() {
        switch (currentTheme) {
            case OCEAN_BREEZE: return new Color(80, 100, 115);
            case FOREST_EMERALD: return new Color(175, 195, 185);
            case SUNSET_CRIMSON: return new Color(230, 175, 175);
            case CYBERPUNK:
            default: return new Color(165, 158, 195);
        }
    }

    public static Color getAccentColor() {
        switch (currentTheme) {
            case OCEAN_BREEZE: return new Color(0, 136, 150);
            case FOREST_EMERALD: return new Color(212, 163, 89);
            case SUNSET_CRIMSON: return new Color(255, 112, 67);
            case CYBERPUNK:
            default: return new Color(191, 64, 255);
        }
    }

    public static Color getButtonBg() {
        switch (currentTheme) {
            case OCEAN_BREEZE: return new Color(0, 150, 166);
            case FOREST_EMERALD: return new Color(212, 163, 89);
            case SUNSET_CRIMSON: return new Color(224, 76, 52);
            case CYBERPUNK:
            default: return new Color(139, 92, 246);
        }
    }

    public static Color getButtonHoverBg() {
        switch (currentTheme) {
            case OCEAN_BREEZE: return new Color(0, 172, 191);
            case FOREST_EMERALD: return new Color(230, 188, 114);
            case SUNSET_CRIMSON: return new Color(242, 100, 75);
            case CYBERPUNK:
            default: return new Color(167, 139, 250);
        }
    }

    public static Color getButtonText() {
        switch (currentTheme) {
            case OCEAN_BREEZE:
            case CYBERPUNK:
            case FOREST_EMERALD:
            case SUNSET_CRIMSON:
            default: return Color.WHITE;
        }
    }

    public static Color getSuccessColor() {
        switch (currentTheme) {
            case OCEAN_BREEZE: return new Color(46, 125, 50);
            case FOREST_EMERALD: return new Color(92, 178, 105);
            case SUNSET_CRIMSON: return new Color(46, 178, 125); // customized vibrant green
            case CYBERPUNK:
            default: return new Color(16, 185, 129);
        }
    }

    public static Color getErrorColor() {
        switch (currentTheme) {
            case OCEAN_BREEZE: return new Color(198, 40, 40);
            case FOREST_EMERALD: return new Color(224, 94, 94);
            case SUNSET_CRIMSON: return new Color(255, 140, 140);
            case CYBERPUNK:
            default: return new Color(239, 68, 68);
        }
    }

    public static Color getCardBg() {
        switch (currentTheme) {
            case OCEAN_BREEZE: return new Color(255, 255, 255, 210);
            case FOREST_EMERALD: return new Color(38, 66, 56, 180);
            case SUNSET_CRIMSON: return new Color(84, 26, 36, 180);
            case CYBERPUNK:
            default: return new Color(30, 24, 54, 180);
        }
    }

    public static Color getCardHoverBg() {
        switch (currentTheme) {
            case OCEAN_BREEZE: return new Color(245, 250, 252);
            case FOREST_EMERALD: return new Color(48, 82, 70, 210);
            case SUNSET_CRIMSON: return new Color(104, 34, 46, 210);
            case CYBERPUNK:
            default: return new Color(42, 34, 76, 210);
        }
    }

    // --- Font Helpers ---

    public static Font getFont(String name, int style, int size) {
        // Fallbacks are handled naturally by system
        return new Font(name, style, size);
    }

    public static Font getTitleFont(int size) {
        return getFont("Outfit", Font.BOLD, size);
    }

    public static Font getBodyFont(int size) {
        return getFont("Inter", Font.PLAIN, size);
    }
}
