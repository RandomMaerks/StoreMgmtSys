package Addon;

import ThemedContainer.Theme;
import com.toedter.calendar.JCalendar;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.text.JTextComponent;

public class Calendar extends JFrame {
    private JCalendar calendar;
    
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public Calendar(JTextComponent target) {
        // Window initialization
        
        setTitle("Chọn ngày...");
        setSize(300, 300);
        setMinimumSize(new java.awt.Dimension(300, 300));
        setResizable(false);
        setLocationRelativeTo(null);
        
        // Object initialization

        calendar = new JCalendar();

        JLabel lblDate = new JLabel("Ngày được chọn: ");

        JTextField txtDate = new JTextField(12);
        txtDate.setEditable(false);

        JButton btnToday = new JButton("Hôm nay");
        btnToday.addActionListener(e -> {
            calendar.setDate(new Date());
            updateSelectedDate(txtDate);
        });
        
        JButton btnSelect = new JButton("Chọn");
        btnSelect.addActionListener(e -> {
            target.setText(txtDate.getText());
            setVisible(false);
        });
        
        // Main layout setup
        
        BorderLayout bl = new BorderLayout(10, 10);
        setLayout(bl);
        
        JPanel topPanel = new JPanel();
        topPanel.add(lblDate);
        topPanel.add(txtDate);
        add(topPanel, BorderLayout.NORTH);
        
        add(calendar, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnToday);
        bottomPanel.add(btnSelect);
        add(bottomPanel, BorderLayout.SOUTH);

        // Calendar logic
        
        updateSelectedDate(txtDate);
        calendar.addPropertyChangeListener("calendar", e -> {
            updateSelectedDate(txtDate);
        });
    }

    private void updateSelectedDate(JTextField txtDate) {
        Date date = calendar.getDate();
        txtDate.setText(sdf.format(date));
    }
}
