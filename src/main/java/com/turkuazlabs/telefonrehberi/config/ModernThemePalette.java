// # Dosya Yolu: C:/Projects/TelefonRehberi/src/main/java/com/turkuazlabs/telefonrehberi/config/ModernThemePalette.java
// # Amac: Turkuaz marka kimligini acik ve koyu temalarda tutarli, sakin ve erisilebilir semantik renk tokenlariyla sunar.
// # Config - Java
// # Version: 3.0.0
// # Aciklama: Tema v3 paleti; arka plan, yuzey, border, metin, secim, focus, kontrol, durum ve aksiyon renklerini tek kaynaktan yonetir.
// # Bagimli Oldugu Katman: Config
package com.turkuazlabs.telefonrehberi.config;

import javax.swing.UIManager;
import java.awt.Color;

public final class ModernThemePalette {
    private static final Color BRAND_LOGO = new Color(18, 140, 126);
    private static final Color BRAND_300 = new Color(99, 218, 205);
    private static final Color BRAND_400 = new Color(48, 196, 180);
    private static final Color BRAND_600 = new Color(11, 123, 111);
    private static final Color BRAND_700 = new Color(8, 105, 96);
    private static final Color BRAND_800 = new Color(7, 88, 81);

    // Exact palette candidate 2afad1d1d34ce7cd88443aeee9f608d53dad33c0 (DevStandards v3.6.1).
    private static final Color LIGHT_BACKGROUND = new Color(0xF5F5F7);
    private static final Color LIGHT_BACKGROUND_ALT = new Color(0xECECEF);
    private static final Color LIGHT_SURFACE = new Color(0xFFFFFF);
    private static final Color LIGHT_SURFACE_ELEVATED = new Color(0xFFFFFF);
    private static final Color LIGHT_SURFACE_MUTED = new Color(0xECECEF);
    private static final Color LIGHT_BORDER = new Color(0x787880);
    private static final Color LIGHT_BORDER_STRONG = new Color(0x0055A5);
    private static final Color LIGHT_TEXT = new Color(0x1D1D1F);
    private static final Color LIGHT_TEXT_SECONDARY = new Color(0x5B5B60);
    private static final Color LIGHT_TEXT_MUTED = new Color(0x5B5B60);
    private static final Color LIGHT_SIDEBAR = new Color(0xFFFFFF);
    private static final Color LIGHT_SIDEBAR_TEXT = new Color(0x1D1D1F);
    private static final Color LIGHT_SIDEBAR_MUTED = new Color(0x5B5B60);
    private static final Color LIGHT_ACCENT_SOFT = new Color(0xECECEF);
    private static final Color LIGHT_SELECTION = new Color(0xECECEF);
    private static final Color LIGHT_CONTROL_HOVER = new Color(0xECECEF);
    private static final Color LIGHT_CONTROL_PRESSED = new Color(0xF5F5F7);
    private static final Color LIGHT_DISABLED_SURFACE = new Color(0xECECEF);
    private static final Color LIGHT_PRIMARY = new Color(0x005DB8);
    private static final Color LIGHT_ON_PRIMARY = new Color(0xFFFFFF);
    private static final Color LIGHT_ACCENT = new Color(0x0A84FF);
    private static final Color LIGHT_FOCUS = new Color(0x0055A5);

    private static final Color DARK_BACKGROUND = new Color(0x202020);
    private static final Color DARK_BACKGROUND_ALT = new Color(0x383838);
    private static final Color DARK_SURFACE = new Color(0x2B2B2B);
    private static final Color DARK_SURFACE_ELEVATED = new Color(0x2B2B2B);
    private static final Color DARK_SURFACE_MUTED = new Color(0x383838);
    private static final Color DARK_BORDER = new Color(0x8C8C8C);
    private static final Color DARK_BORDER_STRONG = new Color(0x9BCBFF);
    private static final Color DARK_TEXT = new Color(0xF5F5F5);
    private static final Color DARK_TEXT_SECONDARY = new Color(0xC8C8C8);
    private static final Color DARK_TEXT_MUTED = new Color(0xC8C8C8);
    private static final Color DARK_SIDEBAR = new Color(0x2B2B2B);
    private static final Color DARK_SIDEBAR_TEXT = new Color(0xF5F5F5);
    private static final Color DARK_SIDEBAR_MUTED = new Color(0xC8C8C8);
    private static final Color DARK_ACCENT_SOFT = new Color(0x383838);
    private static final Color DARK_SELECTION = new Color(0x383838);
    private static final Color DARK_CONTROL_HOVER = new Color(0x383838);
    private static final Color DARK_CONTROL_PRESSED = new Color(0x202020);
    private static final Color DARK_DISABLED_SURFACE = new Color(0x383838);
    private static final Color DARK_PRIMARY = new Color(0x8EC5FF);
    private static final Color DARK_ON_PRIMARY = new Color(0x101B2A);
    private static final Color DARK_ACCENT = new Color(0x60CDFF);
    private static final Color DARK_FOCUS = new Color(0x9BCBFF);

    private static final Color TURKUAZ_BACKGROUND = new Color(0xE9FBF9);
    private static final Color TURKUAZ_BACKGROUND_ALT = new Color(0xCCFBF1);
    private static final Color TURKUAZ_SURFACE = new Color(0xFFFFFF);
    private static final Color TURKUAZ_SURFACE_ELEVATED = new Color(0xFFFFFF);
    private static final Color TURKUAZ_SURFACE_MUTED = new Color(0xCCFBF1);
    private static final Color TURKUAZ_BORDER = new Color(0x0F766E);
    private static final Color TURKUAZ_BORDER_STRONG = new Color(0x115E59);
    private static final Color TURKUAZ_TEXT = new Color(0x115E59);
    private static final Color TURKUAZ_TEXT_SECONDARY = new Color(0x475569);
    private static final Color TURKUAZ_TEXT_MUTED = new Color(0x475569);
    private static final Color TURKUAZ_SIDEBAR = new Color(0xFFFFFF);
    private static final Color TURKUAZ_SIDEBAR_TEXT = new Color(0x115E59);
    private static final Color TURKUAZ_SIDEBAR_MUTED = new Color(0x475569);
    private static final Color TURKUAZ_ACCENT_SOFT = new Color(0xCCFBF1);
    private static final Color TURKUAZ_SELECTION = new Color(0xCCFBF1);
    private static final Color TURKUAZ_CONTROL_HOVER = new Color(0xCCFBF1);
    private static final Color TURKUAZ_CONTROL_PRESSED = new Color(0xE9FBF9);
    private static final Color TURKUAZ_DISABLED_SURFACE = new Color(0xCCFBF1);
    private static final Color TURKUAZ_PRIMARY = new Color(0x0F766E);
    private static final Color TURKUAZ_ON_PRIMARY = new Color(0xFFFFFF);
    private static final Color TURKUAZ_ACCENT = new Color(0x0D9488);
    private static final Color TURKUAZ_FOCUS = new Color(0x115E59);

    private static final Color LIGHT_DANGER = new Color(190, 45, 54);
    private static final Color LIGHT_DANGER_BORDER = new Color(229, 169, 174);
    private static final Color LIGHT_DANGER_SOFT = new Color(253, 236, 238);
    private static final Color LIGHT_DANGER_HOVER = new Color(250, 221, 224);
    private static final Color LIGHT_DANGER_PRESSED = new Color(247, 207, 211);

    private static final Color DARK_DANGER = new Color(255, 132, 139);
    private static final Color DARK_DANGER_BORDER = new Color(122, 64, 71);
    private static final Color DARK_DANGER_SOFT = new Color(60, 32, 37);
    private static final Color DARK_DANGER_HOVER = new Color(74, 37, 43);
    private static final Color DARK_DANGER_PRESSED = new Color(86, 42, 49);

    private static final Color[] LIGHT_AVATAR_COLORS = {
            new Color(26, 143, 95),
            BRAND_600,
            new Color(45, 126, 184),
            new Color(111, 86, 158),
            new Color(191, 91, 67),
            new Color(173, 112, 0)
    };

    private static final Color[] DARK_AVATAR_COLORS = {
            new Color(64, 190, 132),
            BRAND_400,
            new Color(91, 166, 219),
            new Color(153, 126, 201),
            new Color(225, 126, 103),
            new Color(221, 167, 67)
    };

    public static boolean isDark() {
        return UIManager.getBoolean("laf.dark");
    }

    public static boolean isTurkuaz() {
        return UIManager.getBoolean("turkuaz.theme");
    }

    private static Color pick(Color light, Color dark, Color turkuaz) {
        return isTurkuaz() ? turkuaz : isDark() ? dark : light;
    }

    public static Color background() {
        return pick(LIGHT_BACKGROUND, DARK_BACKGROUND, TURKUAZ_BACKGROUND);
    }

    public static Color backgroundAlt() {
        return pick(LIGHT_BACKGROUND_ALT, DARK_BACKGROUND_ALT, TURKUAZ_BACKGROUND_ALT);
    }

    public static Color surface() {
        return pick(LIGHT_SURFACE, DARK_SURFACE, TURKUAZ_SURFACE);
    }

    public static Color surfaceElevated() {
        return pick(LIGHT_SURFACE_ELEVATED, DARK_SURFACE_ELEVATED, TURKUAZ_SURFACE_ELEVATED);
    }

    public static Color surfaceMuted() {
        return pick(LIGHT_SURFACE_MUTED, DARK_SURFACE_MUTED, TURKUAZ_SURFACE_MUTED);
    }

    public static Color border() {
        return pick(LIGHT_BORDER, DARK_BORDER, TURKUAZ_BORDER);
    }

    public static Color borderStrong() {
        return pick(LIGHT_BORDER_STRONG, DARK_BORDER_STRONG, TURKUAZ_BORDER_STRONG);
    }

    public static Color textPrimary() {
        return pick(LIGHT_TEXT, DARK_TEXT, TURKUAZ_TEXT);
    }

    public static Color textSecondary() {
        return pick(LIGHT_TEXT_SECONDARY, DARK_TEXT_SECONDARY, TURKUAZ_TEXT_SECONDARY);
    }

    public static Color textMuted() {
        return pick(LIGHT_TEXT_MUTED, DARK_TEXT_MUTED, TURKUAZ_TEXT_MUTED);
    }

    public static Color avatarColor(String key) {
        Color[] colors = isDark() ? DARK_AVATAR_COLORS : LIGHT_AVATAR_COLORS;
        int hash = key == null ? 0 : key.hashCode();
        return colors[Math.floorMod(hash, colors.length)];
    }

    public static Color accent() {
        return pick(LIGHT_PRIMARY, DARK_PRIMARY, TURKUAZ_PRIMARY);
    }

    public static Color accentStrong() {
        return pick(LIGHT_PRIMARY, DARK_PRIMARY, TURKUAZ_PRIMARY);
    }

    public static Color accentSoft() {
        return pick(LIGHT_ACCENT_SOFT, DARK_ACCENT_SOFT, TURKUAZ_ACCENT_SOFT);
    }

    public static Color selectionBackground() {
        return pick(LIGHT_SELECTION, DARK_SELECTION, TURKUAZ_SELECTION);
    }

    public static Color selectionForeground() {
        return textPrimary();
    }

    public static Color controlHover() {
        return pick(LIGHT_CONTROL_HOVER, DARK_CONTROL_HOVER, TURKUAZ_CONTROL_HOVER);
    }

    public static Color controlPressed() {
        return pick(LIGHT_CONTROL_PRESSED, DARK_CONTROL_PRESSED, TURKUAZ_CONTROL_PRESSED);
    }

    public static Color disabledSurface() {
        return pick(LIGHT_DISABLED_SURFACE, DARK_DISABLED_SURFACE, TURKUAZ_DISABLED_SURFACE);
    }

    public static Color disabledText() {
        return textMuted();
    }

    public static Color focusRing() {
        return pick(LIGHT_FOCUS, DARK_FOCUS, TURKUAZ_FOCUS);
    }

    public static Color actionFill() {
        return pick(LIGHT_PRIMARY, DARK_PRIMARY, TURKUAZ_PRIMARY);
    }

    public static Color actionHover() {
        return pick(LIGHT_FOCUS, DARK_FOCUS, TURKUAZ_FOCUS);
    }

    public static Color actionPressed() {
        return actionHover();
    }

    public static Color actionForeground() {
        return pick(LIGHT_ON_PRIMARY, DARK_ON_PRIMARY, TURKUAZ_ON_PRIMARY);
    }

    public static Color brandAccent() {
        return BRAND_LOGO;
    }

    public static Color brandAccent(boolean dark) {
        return BRAND_LOGO;
    }

    public static Color brandGlyph(boolean dark) {
        return Color.WHITE;
    }

    public static Color success() {
        return isDark() ? new Color(74, 195, 141) : new Color(22, 138, 93);
    }

    public static Color warning() {
        return isDark() ? new Color(231, 185, 90) : new Color(167, 106, 0);
    }

    public static Color danger() {
        return isDark() ? DARK_DANGER : LIGHT_DANGER;
    }

    public static Color dangerBorder() {
        return isDark() ? DARK_DANGER_BORDER : LIGHT_DANGER_BORDER;
    }

    public static Color dangerSoft() {
        return isDark() ? DARK_DANGER_SOFT : LIGHT_DANGER_SOFT;
    }

    public static Color dangerHover() {
        return isDark() ? DARK_DANGER_HOVER : LIGHT_DANGER_HOVER;
    }

    public static Color dangerPressed() {
        return isDark() ? DARK_DANGER_PRESSED : LIGHT_DANGER_PRESSED;
    }

    public static Color sidebarStart() {
        return pick(LIGHT_SIDEBAR, DARK_SIDEBAR, TURKUAZ_SIDEBAR);
    }

    public static Color sidebarEnd() {
        return sidebarStart();
    }

    public static Color sidebarText() {
        return pick(LIGHT_SIDEBAR_TEXT, DARK_SIDEBAR_TEXT, TURKUAZ_SIDEBAR_TEXT);
    }

    public static Color sidebarMutedText() {
        return pick(LIGHT_SIDEBAR_MUTED, DARK_SIDEBAR_MUTED, TURKUAZ_SIDEBAR_MUTED);
    }

    public static Color sidebarHover() {
        return surfaceMuted();
    }

    public static Color sidebarActive() {
        return accentSoft();
    }

    public static Color sidebarActiveText() {
        return accentStrong();
    }

    public static Color shadow() {
        return isDark() ? new Color(0, 0, 0, 64) : new Color(23, 35, 41, 18);
    }

    public static Color inputBackground() {
        return surface();
    }

    public static Color tableHeaderBackground() {
        return surfaceMuted();
    }

    public static Color scrollbarThumb() {
        return borderStrong();
    }

    public static Color scrollbarHoverThumb() {
        return borderStrong();
    }

    private ModernThemePalette() {
    }
}
