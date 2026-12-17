package ThemedContainer;

import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

public class MatteBorderPanel extends JPanel {
    public MatteBorderPanel() {
        super();
    }
    public MatteBorderPanel(Color background, Color border) {
        super();
        setBackground(background);
        setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, border));
    }
    public MatteBorderPanel(Color background, Color border, int thickness) {
        super();
        setBackground(background);
        setBorder(BorderFactory.createMatteBorder(thickness, 0, 0, 0, border));
    }
    
    public void set_border(Color border, int thickness) {
        setBorder(BorderFactory.createMatteBorder(thickness, 0, 0, 0, border));
    }
}
