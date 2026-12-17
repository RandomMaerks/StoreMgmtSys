package ThemedContainer;

import java.awt.Color;
import javax.swing.GroupLayout;
import javax.swing.JLabel;

public class CardPanel extends MatteBorderPanel {
    private JLabel lb_title;
    private JLabel lb_data;
    
    public CardPanel(Color background, Color border, String title, String data) {
        super(background, border);
        
        lb_title = new JLabel(title);
        
        lb_data = new JLabel(data);
        lb_data.setFont(Theme.FNT_TITLE);
        
        GroupLayout gl_main = new GroupLayout(this);
        setLayout(gl_main);
        gl_main.setAutoCreateGaps(true);
        gl_main.setAutoCreateContainerGaps(true);
        
        gl_main.setHorizontalGroup(
            gl_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_title)
            .addComponent(lb_data)
        );
        gl_main.setVerticalGroup(
            gl_main.createSequentialGroup()
            .addComponent(lb_title)
            .addComponent(lb_data)
        );
    }
    
    public void set_data(String data) {
        this.lb_data.setText(data);
        revalidate();
        repaint();
    }
    
    public void set_title(String title) {
        this.lb_title.setText(title);
        revalidate();
        repaint();
    }
}
