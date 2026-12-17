package ThemedContainer;

import java.awt.Color;
import java.awt.Font;

public abstract class Theme {
    public static Color CLR_PRIMARY = new Color(20, 98, 57);
    public static Color CLR_SECONDARY = new Color(131, 153, 58);
    
    public static Color CLR_SUBTITLE = new Color(120, 120, 120);
    public static Color CLR_POPUP_ALPHA = new Color(0, 0, 0, 50);
        
    public static Font FNT_TITLE = new Font("Segoe UI", Font.BOLD, 24);
    public static Font FNT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 16);
    
    public static Font FNT_BOLD = new Font(Font.SANS_SERIF, Font.BOLD, 12);
    
    public static int TOP_PADDING = 3;
    public static int LEFT_PADDING = 3;
    public static int BOTTOM_PADDING = 3;
    public static int RIGHT_PADDING = 3;
    
    public static String parse_currency(int amount) {
        return String.format("%,dđ", amount).replace(",", ".");
    }
}
