package ThemedContainer;

import java.awt.Color;
import java.awt.Font;

public abstract class Theme {
    public static Color CLR_PRIMARY = new Color(19, 34, 101);
    public static Color CLR_SECONDARY = new Color(24, 13, 28);
    
    public static Color CLR_SUBTITLE = new Color(80, 96, 145);
    public static Color CLR_POPUP_ALPHA = new Color(0, 0, 0, 50);
    
    public static Color POSITIVE = new Color(97, 204, 115);
    public static Color NEUTRAL = new Color(237, 209, 99);
    public static Color NEGATIVE = new Color(216, 122, 101);    
        
    public static Font FNT_TITLE = new Font("Segoe UI", Font.BOLD, 24);
    public static Font FNT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 16);
    
    public static Font FNT_BOLD = new Font("Segoe UI", Font.BOLD, 12);
    public static Font FNT_REGULAR = new Font(Font.SANS_SERIF, Font.PLAIN, 12);
    
    public static int TOP = 3;
    public static int LEFT = 3;
    public static int BOTTOM = 3;
    public static int RIGHT = 3;
    
    public static String parse_currency(int amount) {
        return String.format("%,dđ", amount).replace(",", ".");
    }
}
