package ThemedContainer;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JPanel;

public class PopupPanel extends JPanel {        
    public PopupPanel() {
        super();
    }
    public PopupPanel(JPanel popup, int max_width, int max_height) {
        super();
        
        setBackground(Theme.CLR_POPUP_ALPHA);
        
        popup.setMaximumSize(new Dimension(max_width, max_height));
        
        setLayout(new GridBagLayout());
        add(popup, new GridBagConstraints());
    }
}
