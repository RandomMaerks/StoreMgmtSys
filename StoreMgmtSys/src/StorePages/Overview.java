package StorePages;

import Entities.Invoice;
import Entities.Product;
import StoreMgmtSys.Data;
import ThemedContainer.CardPanel;
import ThemedContainer.ColoredButton;
import ThemedContainer.Theme;

import java.awt.Color;
import javax.swing.*;

import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;

public class Overview extends JPanel {
    protected Data data = null;
    
    public Overview(Data data) {
        this.data = data;
        init_components();
        
        set_date();        
        calculate_data();
    }
    
    public void set_callback_on_btn_selling_clicked(Runnable callback) {
        btn_selling.addActionListener(e -> callback.run());
    }
    
    public void set_date() { lb_date.setText("Hôm nay, " + data.get_date_string()); }
    
    public void set_revenue_total(int amount) { pn_revenue_total.set_data(Theme.parse_currency(amount)); }
    public void set_profit_total(int amount) { pn_profit_total.set_data(Theme.parse_currency(amount)); }
    public void set_invoice_total(int amount) { pn_invoice_total.set_data(amount + ""); }
    public void set_prod_runninglow(int amount) { pn_prod_runninglow.set_data(amount + ""); }
    public void set_prod_nearexpiry(int amount) { pn_prod_nearexpiry.set_data(amount + ""); }
    
    private void calculate_data() {
        int revenue_total = 0;
        int profit_total = 0;
        int invoice_total = 0;
        int prod_runninglow = 0;
        int prod_nearexpiry = 0;
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        
        LocalDate today_date = LocalDate.now();
        
        for (Invoice i : data.invoice_list) {
            LocalDate invoice_date = LocalDate.parse(sdf.format(i.get_date()));
            boolean is_today_or_after = !invoice_date.isBefore(today_date);
            
            if (is_today_or_after) {
                revenue_total += i.get_total();
                profit_total += i.get_total_grossprofit();
                invoice_total++;
            }
        }
        
        set_revenue_total(revenue_total);
        set_profit_total(profit_total);
        set_invoice_total(invoice_total);
        
        for (Product p : data.product_list) {
            if (p.running_low()) { prod_runninglow++; }
        }
        
        set_prod_runninglow(prod_runninglow);
    }
    
    public void reset() {
        set_date();        
        calculate_data();
    }
    
    // <editor-fold defaultstate="collapsed" desc="UI component initialization"> 
    private void init_components() {
        // Object initialization
        
        lb_title = new JLabel("Tổng quan");
        lb_title.setFont(Theme.FNT_TITLE);
        
        lb_date = new JLabel();
        lb_date.setForeground(Theme.CLR_SUBTITLE);
        
        btn_selling = new ColoredButton("Mở màn hình bán hàng");
        btn_selling.setBackground(Theme.CLR_PRIMARY);
        btn_selling.setForeground(Color.WHITE);
        
        pn_revenue_total = new CardPanel(Color.WHITE, Theme.POSITIVE, "Doanh thu hôm nay", "0đ");
        pn_profit_total = new CardPanel(Color.WHITE, Theme.POSITIVE, "Lợi nhuận gộp", "0đ");
        pn_invoice_total = new CardPanel(Color.WHITE, Theme.POSITIVE, "Số hoá đơn", "0");
        pn_prod_runninglow = new CardPanel(Color.WHITE, Theme.NEUTRAL, "Sắp hết / hết hàng", "0");
        pn_prod_nearexpiry = new CardPanel(Color.WHITE, Theme.NEUTRAL, "Sắp hết hạn / hết hạn", "0");

        pn_statistics = new JPanel();
        
        pn_revenue_recent = new JPanel();
        pn_revenue_recent.setBackground(Color.WHITE);
        
        lb_revenue_recent = new JLabel("Doanh thu 7 ngày gần nhất");
        
        pn_prod_needinspection = new JPanel();
        pn_prod_needinspection.setBackground(Color.WHITE);
        
        lb_prod_needinspection = new JLabel("Cần xử lý");

        // Overview statistics all panels combined
        
        GroupLayout gl_statistics = new GroupLayout(pn_statistics);
        pn_statistics.setLayout(gl_statistics);
        gl_statistics.setAutoCreateGaps(true);
        
        gl_statistics.setHorizontalGroup(
            gl_statistics.createSequentialGroup()
            .addGroup(gl_statistics.createParallelGroup()
                .addComponent(pn_revenue_total, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                .addComponent(pn_revenue_total)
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
    private JPanel pn_statistics;
    private CardPanel pn_revenue_total;
    private CardPanel pn_profit_total;
    private CardPanel pn_invoice_total;
    private CardPanel pn_prod_runninglow;
    private CardPanel pn_prod_nearexpiry;
    
    private JPanel pn_revenue_recent;
    private JLabel lb_revenue_recent;
    private JPanel pn_prod_needinspection;
    private JLabel lb_prod_needinspection;
    // </editor-fold>
}
