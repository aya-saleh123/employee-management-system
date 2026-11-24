package src.Frontend.mainframe;

import java.awt.Color;
import javax.swing.UIManager;

public class Theme {

    public static boolean dark = false;

    // Primary colors
    public static final Color PRIMARY = Color.decode("#7B61FF");
    public static final Color PRIMARY_HOVER = Color.decode("#5B43D6");
    public static final Color PINK = Color.decode("#EC4899");
    public static final Color DANGER = Color.decode("#DC5555");

    // Light mode
    public static final Color LIGHT_BG = Color.decode("#F8FAFC");
    public static final Color LIGHT_SURFACE = Color.decode("#FFFFFF");
    public static final Color LIGHT_SUBTLE = Color.decode("#F1EDFA");
    public static final Color LIGHT_TEXT = Color.decode("#211B3A");
    public static final Color LIGHT_MUTED = Color.decode("#77718D");
    public static final Color LIGHT_BORDER = Color.decode("#E7E1F2");

    // Dark mode
    public static final Color DARK_BG = Color.decode("#171529");
    public static final Color DARK_SIDEBAR = Color.decode("#1D1A35");
    public static final Color DARK_SURFACE = Color.decode("#25213F");
    public static final Color DARK_SUBTLE = Color.decode("#302A50");
    public static final Color DARK_TEXT = Color.decode("#F6F3FF");
    public static final Color DARK_MUTED = Color.decode("#AAA3C4");
    public static final Color DARK_BORDER = Color.decode("#3B355B");

    public static Color background() {
        return dark ? DARK_BG : LIGHT_BG;
    }

    public static Color sidebar() {
        return dark ? DARK_SIDEBAR : LIGHT_SURFACE;
    }

    public static Color surface() {
        return dark ? DARK_SURFACE : LIGHT_SURFACE;
    }

    public static Color subtle() {
        return dark ? DARK_SUBTLE : LIGHT_SUBTLE;
    }

    public static Color text() {
        return dark ? DARK_TEXT : LIGHT_TEXT;
    }

    public static Color muted() {
        return dark ? DARK_MUTED : LIGHT_MUTED;
    }

    public static Color border() {
        return dark ? DARK_BORDER : LIGHT_BORDER;
    }

    public static void applySwingDefaults() {

        UIManager.put("Panel.background", background());
        UIManager.put("Label.foreground", text());
        UIManager.put("OptionPane.background", surface());

    }
    public static Color hover() {
    return dark
        ? Color.decode("#383052")
        : Color.decode("#F3EFFF");
    }

    public static Color selectedRow() {
        return dark
            ? Color.decode("#393052")
            : Color.decode("#F1EDFA");
        }
}