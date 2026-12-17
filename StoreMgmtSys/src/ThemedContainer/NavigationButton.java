package ThemedContainer;

import java.awt.Color;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.SwingConstants;

public class NavigationButton extends JButton {
    private Color clr = Theme.CLR_PRIMARY.brighter();
    public boolean is_activated = false;
    
    public NavigationButton() {
        super();
    }
    
    public NavigationButton(String text) {
        super("🟩   " + text);
        
        setBackground(clr);
        setForeground(Color.WHITE);
        setHorizontalAlignment(SwingConstants.LEFT);
        setBorderPainted(false);
        setFocusPainted(false);
        setMargin(new Insets(3, 0, 3, 0));
        setOpaque(false);
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                setOpaque(true);
            }
            @Override
            public void mouseExited(MouseEvent event) {
                if (!is_activated) setOpaque(false);
            }
        });
    }
    
    public void set_activated(boolean checked) {
        this.is_activated = checked;
        setOpaque(checked);
        revalidate();
        repaint();
    }
}
