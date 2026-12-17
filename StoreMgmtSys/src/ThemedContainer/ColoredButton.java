package ThemedContainer;

import java.awt.Color;
import javax.swing.JButton;

public class ColoredButton extends JButton {
    public ColoredButton() {
        super();
    }
    public ColoredButton(String text) {
        super(text);
    }
    public ColoredButton(String text, Color background, Color foreground) {
        super(text);
        setBackground(background);
        setForeground(foreground);
    }
}
