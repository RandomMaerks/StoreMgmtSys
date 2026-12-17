package StorePages;

import StoreMgmtSys.Data;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

import java.awt.event.*;

public class Overview extends JPanel {    
    public Overview(Data data) {        
        init_components();
    }
    
    public void set_callback(Runnable callback) {
        btn_selling.addActionListener(e -> callback.run());
    }
    
    public void set_date(String date) { lb_date.setText("Hôm nay, " + date); }
    
    public void set_profit_current(int amount) { lb_profit_current.setText(amount + " VND"); }
    public void set_profit_total(int amount) { lb_profit_total.setText(amount + " VND"); }
    public void set_invoice_total(int amount) { lb_invoice_total.setText(amount + ""); }
    public void set_prod_runninglow(int amount) { lb_prod_runninglow.setText(amount + ""); }
    public void set_prod_nearexpiry(int amount) { lb_prod_nearexpiry.setText(amount + ""); }
    
    // <editor-fold defaultstate="collapsed" desc="UI component initialization"> 
    private void init_components() {        
        Color clr_primary = new Color(20, 98, 57);
        
        Font fnt_title = new Font("Segoe UI", Font.BOLD, 24);
        Font fnt_subtitle = new Font("Segoe UI", Font.BOLD, 16);
        
        // Object initialization
        
        lb_title = new JLabel("Tổng quan");
        lb_title.setFont(fnt_title);
        
        lb_date = new JLabel();
        lb_date.setForeground(Color.GRAY);
        
        btn_selling = new JButton("Mở màn hình bán hàng");
        btn_selling.setBackground(clr_primary);
        btn_selling.setForeground(Color.WHITE);
        
        lb_profit_current_title = new JLabel("Doanh thu hôm nay");
        lb_profit_total_title = new JLabel("Lợi nhuận gộp");
        lb_invoice_total_title = new JLabel("Số hoá đơn");
        lb_prod_runninglow_title = new JLabel("Sắp hết / hết hàng");
        lb_prod_nearexpiry_title = new JLabel("Sắp hết hạn / hết hạn");
        
        lb_profit_current = new JLabel("0 VND");
        lb_profit_current.setFont(fnt_subtitle);
        
        lb_profit_total = new JLabel("0 VND");
        lb_profit_total.setFont(fnt_subtitle);
        
        lb_invoice_total = new JLabel("0");
        lb_invoice_total.setFont(fnt_subtitle);
        
        lb_prod_runninglow = new JLabel("0");
        lb_prod_runninglow.setFont(fnt_subtitle);
        
        lb_prod_nearexpiry = new JLabel("0");
        lb_prod_nearexpiry.setFont(fnt_subtitle);
        
        pn_statistics = new JPanel();
        
        pn_profit_current = new JPanel();
        pn_profit_current.setBackground(Color.WHITE);
        pn_profit_current.setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, clr_primary));
        
        pn_profit_total = new JPanel();
        pn_profit_total.setBackground(Color.WHITE);
        pn_profit_total.setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, clr_primary));
        
        pn_invoice_total = new JPanel();
        pn_invoice_total.setBackground(Color.WHITE);
        pn_invoice_total.setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, clr_primary));
        
        pn_prod_runninglow = new JPanel();
        pn_prod_runninglow.setBackground(Color.WHITE);
        pn_prod_runninglow.setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, Color.ORANGE));
        
        pn_prod_nearexpiry = new JPanel();     
        pn_prod_nearexpiry.setBackground(Color.WHITE);
        pn_prod_nearexpiry.setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, Color.ORANGE));
        
        // Overview statistics panels
        
        GroupLayout gl_profit_current = new GroupLayout(pn_profit_current);
        pn_profit_current.setLayout(gl_profit_current);
        gl_profit_current.setAutoCreateGaps(true);
        gl_profit_current.setAutoCreateContainerGaps(true);
        
        gl_profit_current.setHorizontalGroup(
            gl_profit_current.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_profit_current_title)
            .addComponent(lb_profit_current)
        );
        gl_profit_current.setVerticalGroup(
            gl_profit_current.createSequentialGroup()
            .addComponent(lb_profit_current_title)
            .addComponent(lb_profit_current)
        );
        
        GroupLayout gl_profit_total = new GroupLayout(pn_profit_total);
        pn_profit_total.setLayout(gl_profit_total);
        gl_profit_total.setAutoCreateGaps(true);
        gl_profit_total.setAutoCreateContainerGaps(true);
        
        gl_profit_total.setHorizontalGroup(
            gl_profit_total.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_profit_total_title)
            .addComponent(lb_profit_total)
        );
        gl_profit_total.setVerticalGroup(
            gl_profit_total.createSequentialGroup()
            .addComponent(lb_profit_total_title)
            .addComponent(lb_profit_total)
        );
        
        GroupLayout gl_invoice_total = new GroupLayout(pn_invoice_total);
        pn_invoice_total.setLayout(gl_invoice_total);
        gl_invoice_total.setAutoCreateGaps(true);
        gl_invoice_total.setAutoCreateContainerGaps(true);
        
        gl_invoice_total.setHorizontalGroup(
            gl_invoice_total.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_invoice_total_title)
            .addComponent(lb_invoice_total)
        );
        gl_invoice_total.setVerticalGroup(
            gl_invoice_total.createSequentialGroup()
            .addComponent(lb_invoice_total_title)
            .addComponent(lb_invoice_total)
        );
        
        GroupLayout gl_prod_runninglow = new GroupLayout(pn_prod_runninglow);
        pn_prod_runninglow.setLayout(gl_prod_runninglow);
        gl_prod_runninglow.setAutoCreateGaps(true);
        gl_prod_runninglow.setAutoCreateContainerGaps(true);
        
        gl_prod_runninglow.setHorizontalGroup(
            gl_prod_runninglow.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_prod_runninglow_title)
            .addComponent(lb_prod_runninglow)
        );
        gl_prod_runninglow.setVerticalGroup(
            gl_prod_runninglow.createSequentialGroup()
            .addComponent(lb_prod_runninglow_title)
            .addComponent(lb_prod_runninglow)
        );
        
        GroupLayout gl_prod_nearexpiry = new GroupLayout(pn_prod_nearexpiry);
        pn_prod_nearexpiry.setLayout(gl_prod_nearexpiry);
        gl_prod_nearexpiry.setAutoCreateGaps(true);
        gl_prod_nearexpiry.setAutoCreateContainerGaps(true);
        
        gl_prod_nearexpiry.setHorizontalGroup(
            gl_prod_nearexpiry.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_prod_nearexpiry_title)
            .addComponent(lb_prod_nearexpiry)
        );
        gl_prod_nearexpiry.setVerticalGroup(
            gl_prod_nearexpiry.createSequentialGroup()
            .addComponent(lb_prod_nearexpiry_title)
            .addComponent(lb_prod_nearexpiry)
        );
        
        // Overview statistics all panels combined
        
        GroupLayout gl_statistics = new GroupLayout(pn_statistics);
        pn_statistics.setLayout(gl_statistics);
        gl_statistics.setAutoCreateGaps(true);
        
        gl_statistics.setHorizontalGroup(
            gl_statistics.createSequentialGroup()
            .addGroup(gl_statistics.createParallelGroup()
                .addComponent(pn_profit_current, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pn_prod_runninglow, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            )
            .addGroup(gl_statistics.createParallelGroup()
                .addComponent(pn_profit_total, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pn_prod_nearexpiry, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)            
            )
            .addComponent(pn_invoice_total, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        gl_statistics.setVerticalGroup(
            gl_statistics.createSequentialGroup()
            .addGroup(gl_statistics.createParallelGroup()
                .addComponent(pn_profit_current)
                .addComponent(pn_profit_total)
                .addComponent(pn_invoice_total)
            )
            .addGroup(gl_statistics.createParallelGroup()
                .addComponent(pn_prod_runninglow)
                .addComponent(pn_prod_nearexpiry)
            )
        );

        // Main layout setup
        
        GroupLayout gl_main = new GroupLayout(this);
        setLayout(gl_main);
        gl_main.setAutoCreateGaps(true);
        gl_main.setAutoCreateContainerGaps(true);
        
        gl_main.setHorizontalGroup(
            gl_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_title)
            .addGroup(gl_main.createSequentialGroup()
                .addComponent(lb_date)
                .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
                .addComponent(btn_selling)
            )
            .addComponent(pn_statistics, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        gl_main.setVerticalGroup(
            gl_main.createSequentialGroup()
            .addComponent(lb_title)
            .addGroup(gl_main.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_date)
                .addComponent(btn_selling, 30, 30, 30)
            )
            .addComponent(pn_statistics)
        );
    }
    // </editor-fold>
    
    // <editor-fold defaultstate="collapsed" desc="Variable declaration">
    private JLabel lb_title;
    private JLabel lb_date;
    private JButton btn_selling;
    private JLabel lb_profit_current_title;
    private JLabel lb_profit_total_title;
    private JLabel lb_invoice_total_title;
    private JLabel lb_prod_runninglow_title;
    private JLabel lb_prod_nearexpiry_title;
    private JLabel lb_profit_current;
    private JLabel lb_profit_total;
    private JLabel lb_invoice_total;
    private JLabel lb_prod_runninglow;
    private JLabel lb_prod_nearexpiry;
    private JPanel pn_statistics;
    private JPanel pn_profit_current;
    private JPanel pn_profit_total;
    private JPanel pn_invoice_total;
    private JPanel pn_prod_runninglow;
    private JPanel pn_prod_nearexpiry;
    // </editor-fold>
}
