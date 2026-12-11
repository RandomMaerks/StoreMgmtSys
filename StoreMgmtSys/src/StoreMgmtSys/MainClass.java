package StoreMgmtSys;

import javax.swing.*;
import java.awt.*;


public class MainClass {
    static JFrame frame_main = new JFrame();

    public static void initialize() {
        JLabel label_sample = new JLabel("Hello world");
        label_sample.setBounds(0, 0, 400, 50);
        frame_main.add(label_sample);

        frame_main.setSize(500, 600);
        frame_main.setLayout(null);
        frame_main.setVisible(true);
    }

    public static void main(String[] args) {
        initialize();
        System.out.println("Hello world");
        System.out.println("DUC DUC DAY");
        System.out.println("Chan điiii");
        
    }
}
