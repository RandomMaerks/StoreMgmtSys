/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Import;

/**
 *
 * @author Admin
 */

import com.toedter.calendar.JCalendar;
import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class Calendar extends JFrame {

    private JCalendar calendar;

    public Calendar() {

        // Thiết lập cửa sổ
        setTitle("LỊCH THÁNG NĂM");
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Giao diện chính
        setLayout(new BorderLayout(10, 10));

        // Tiêu đề
        JLabel title = new JLabel(
                "LỊCH THÁNG NĂM",
                JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.BLUE);
        title.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        add(title, BorderLayout.NORTH);

        // Tạo lịch
        calendar = new JCalendar();

        calendar.setFont(new Font("Arial", Font.PLAIN, 15));

        add(calendar, BorderLayout.CENTER);

        // Khu vực hiển thị ngày được chọn
        JPanel bottomPanel = new JPanel();

        JLabel lblDate = new JLabel("Ngày được chọn: ");

        JTextField txtDate = new JTextField(12);
        txtDate.setEditable(false);

        JButton btnToday = new JButton("Hôm nay");

        bottomPanel.add(lblDate);
        bottomPanel.add(txtDate);
        bottomPanel.add(btnToday);

        add(bottomPanel, BorderLayout.SOUTH);

        // Hiển thị ngày ban đầu
        updateSelectedDate(txtDate);

        // Khi chọn ngày trên lịch
        calendar.addPropertyChangeListener("calendar", e -> {
            updateSelectedDate(txtDate);
        });

        // Nút trở về ngày hiện tại
        btnToday.addActionListener(e -> {
            calendar.setDate(new Date());
            updateSelectedDate(txtDate);
        });

    }

    // Cập nhật ngày được chọn
    private void updateSelectedDate(JTextField txtDate) {

        Date date = calendar.getDate();

        java.text.SimpleDateFormat sdf =
                new java.text.SimpleDateFormat("dd/MM/yyyy");

        txtDate.setText(sdf.format(date));
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Calendar().setVisible(true);
        });

    }
}
