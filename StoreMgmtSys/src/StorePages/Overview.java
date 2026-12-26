package StorePages;

import Entities.Invoice;
import Entities.Product;
import StoreMgmtSys.Data;
import ThemedContainer.CardPanel;
import ThemedContainer.ColoredButton;
import ThemedContainer.Theme;
import java.awt.BorderLayout;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import javax.swing.*;

import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;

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
        
        pn_all_ni_products.removeAll();
        
        for (Product p : data.product_list) {            
            LocalDate product_expiry = LocalDate.parse(sdf.format(p.get_expiry()));
            boolean is_nearexpiry = !product_expiry.isAfter(today_date.plusDays(30));
            boolean is_runninglow = p.running_low();
            
            if (is_runninglow || is_nearexpiry) {
                if (is_runninglow) { prod_runninglow++; }
                if (is_nearexpiry) { prod_nearexpiry++; }
                
                NIProductPanel pn_ni_product = new NIProductPanel(p);
                pn_all_ni_products.add(pn_ni_product);
            }
                
        }
        
        set_prod_runninglow(prod_runninglow);
        set_prod_nearexpiry(prod_nearexpiry);
        
        pn_all_ni_products.revalidate();
        pn_all_ni_products.repaint();
        
        pn_revenue_chart.update_chart();
    }
    
    public void reset() {
        set_date();        
        calculate_data();
    }
    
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
        lb_revenue_recent.setFont(Theme.FNT_SUBTITLE);
        
        pn_revenue_chart = new RevenueChartPanel(this.data);
        pn_revenue_chart.setBackground(Color.WHITE);
        
        pn_prod_needinspection = new JPanel();
        pn_prod_needinspection.setBackground(Color.WHITE);
        
        lb_prod_needinspection = new JLabel("Cần xử lý");
        lb_prod_needinspection.setFont(Theme.FNT_SUBTITLE);
        
        pn_all_ni_products = new JPanel();
        pn_all_ni_products.setLayout(new BoxLayout(pn_all_ni_products, BoxLayout.PAGE_AXIS));
        JScrollPane sp_all_ni_products = new JScrollPane(pn_all_ni_products);
        sp_all_ni_products.setBorder(BorderFactory.createEmptyBorder());
        pn_all_ni_products.setBackground(Color.WHITE);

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
        
        // Revenue by recent dates panel
        
        GroupLayout gl_revenue_recent = new GroupLayout(pn_revenue_recent);
        pn_revenue_recent.setLayout(gl_revenue_recent);
        gl_revenue_recent.setAutoCreateGaps(true);
        gl_revenue_recent.setAutoCreateContainerGaps(true);
        
        gl_revenue_recent.setHorizontalGroup(
            gl_revenue_recent.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_revenue_recent)
            .addComponent(pn_revenue_chart)
        );
        gl_revenue_recent.setVerticalGroup(
            gl_revenue_recent.createSequentialGroup()
            .addComponent(lb_revenue_recent)
            .addComponent(pn_revenue_chart)
        );
        
        // Products needing inspection panel
        
        GroupLayout gl_prod_needinspection = new GroupLayout(pn_prod_needinspection);
        pn_prod_needinspection.setLayout(gl_prod_needinspection);
        gl_prod_needinspection.setAutoCreateGaps(true);
        gl_prod_needinspection.setAutoCreateContainerGaps(true);
        
        gl_prod_needinspection.setHorizontalGroup(
            gl_prod_needinspection.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_prod_needinspection)
            .addComponent(sp_all_ni_products)
        );
        gl_prod_needinspection.setVerticalGroup(
            gl_prod_needinspection.createSequentialGroup()
            .addComponent(lb_prod_needinspection)
            .addComponent(sp_all_ni_products)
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
            .addGroup(gl_main.createSequentialGroup()
                .addComponent(pn_revenue_recent)
                .addComponent(pn_prod_needinspection)
            )
        );
        gl_main.setVerticalGroup(
            gl_main.createSequentialGroup()
            .addComponent(lb_title)
            .addGroup(gl_main.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_date)
                .addComponent(btn_selling, 30, 30, 30)
            )
            .addComponent(pn_statistics)
            .addGroup(gl_main.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(pn_revenue_recent)
                .addComponent(pn_prod_needinspection)
            )
        );
    }
    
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
    private RevenueChartPanel pn_revenue_chart;
    private JPanel pn_prod_needinspection;
    private JLabel lb_prod_needinspection;
    private JPanel pn_all_ni_products;
}

class RevenueChartPanel extends JPanel {
    public Data data = null;
    public JLabel[] lb_dates;
    public JPanel[] pn_charts;
    public String[] dates;
    public Integer[] revenues;
    
    public RevenueChartPanel(Data data) {
        this.data = data;
        update_chart();
    }
    
    public void update_chart() {
        removeAll();
        
        lb_dates = new JLabel[7];
        pn_charts = new JPanel[7];
        
        dates = new String[7];
        revenues = new Integer[7];
        
        LocalDate today_date = LocalDate.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        
        for (int i = 0; i < 7; i++) {
            LocalDate date = today_date.minusDays(7 - i - 1);
            
            String date_string = date.format(dtf);
            dates[i] = date_string;
            
            revenues[i] = 0;
            for (Invoice invoice : data.invoice_list) {
                LocalDate invoice_date = LocalDate.parse(sdf.format(invoice.get_date()));
                if (invoice_date.isEqual(date)) {
                    revenues[i] += invoice.get_total();
                }
            }
        }
        
        int max_revenue = Collections.max(Arrays.asList(revenues));
        
        for (int i = 0; i < 7; i++) {
            lb_dates[i] = new JLabel(dates[i]);
            lb_dates[i].setForeground(Color.GRAY);
            lb_dates[i].setFont(Theme.FNT_REGULAR);
            
            int revenue = revenues[i];
            
            pn_charts[i] = new JPanel() {
                @Override
                public void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g;
                    try {
                        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                        
                        int w = getWidth();
                        int h = getHeight();
                        
                        int hsep = 20;
                        int thickness = (int)(w * 0.75);
                        int newh = max_revenue == 0 ? 0 : (int)((h - hsep) * ((double) revenue / max_revenue));
                        
                        int x = (w - thickness) / 2;
                        int y = h - newh;
                        
                        g2d.setPaint(Color.WHITE);
                        g2d.fillRect(0, 0, w, h);
                        
                        if (newh > 0) {
                            g2d.setPaint(Theme.CLR_PRIMARY);
                            g2d.fillRoundRect(x, y, thickness, newh, 10, 10);
                        }
                        
                        if (revenue > 0) {
                            g2d.setColor(Color.BLACK);
                            g2d.setFont(Theme.FNT_BOLD);
                            String text = String.format("%dk", revenue / 1000);
                            FontMetrics fm = g2d.getFontMetrics();

                            g2d.drawString(text, (w - fm.stringWidth(text)) / 2, y - 5);
                        }                        
                    } finally {
                        g2d.dispose();
                    }
                }
            };
        }
        
        GroupLayout gl_main = new GroupLayout(this);
        setLayout(gl_main);
        
        gl_main.setHorizontalGroup(
            gl_main.createSequentialGroup()
            .addGroup(gl_main.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(pn_charts[0]).addComponent(lb_dates[0])
            )
            .addGroup(gl_main.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(pn_charts[1]).addComponent(lb_dates[1])
            )
            .addGroup(gl_main.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(pn_charts[2]).addComponent(lb_dates[2])
            )
            .addGroup(gl_main.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(pn_charts[3]).addComponent(lb_dates[3])
            )
            .addGroup(gl_main.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(pn_charts[4]).addComponent(lb_dates[4])
            )
            .addGroup(gl_main.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(pn_charts[5]).addComponent(lb_dates[5])
            )
            .addGroup(gl_main.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(pn_charts[6]).addComponent(lb_dates[6])
            )
        );
        gl_main.setVerticalGroup(
            gl_main.createSequentialGroup()
            .addGroup(gl_main.createParallelGroup(GroupLayout.Alignment.TRAILING)
                .addComponent(pn_charts[0])
                .addComponent(pn_charts[1])
                .addComponent(pn_charts[2])
                .addComponent(pn_charts[3])
                .addComponent(pn_charts[4])
                .addComponent(pn_charts[5])
                .addComponent(pn_charts[6])
            )
            .addGap(5, 5, 5)
            .addGroup(gl_main.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(lb_dates[0])
                .addComponent(lb_dates[1])
                .addComponent(lb_dates[2])
                .addComponent(lb_dates[3])
                .addComponent(lb_dates[4])
                .addComponent(lb_dates[5])
                .addComponent(lb_dates[6])
            )
        );
        
        revalidate();
        repaint();
    }
}

class NIProductPanel extends JPanel {
    public JLabel lb_product_name;
    public JPanel pn_product_stock;
    public JPanel pn_product_expiry;
    
    public NIProductPanel(Product product) {        
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        
        lb_product_name = new JLabel(product.get_name());
        
        pn_product_stock = new JPanel();
        
        pn_product_expiry = new JPanel();
        
        JPanel pn_product_state = new JPanel();
        pn_product_state.setOpaque(false);
        pn_product_state.setLayout(new BoxLayout(pn_product_state, BoxLayout.LINE_AXIS));
        
        if (product.out_of_stock()) {
            pn_product_stock.add(new JLabel("Hết hàng"));
            pn_product_stock.setBackground(Theme.NEGATIVE);
        } else if (product.running_low()) {
            pn_product_stock.add(new JLabel("Sắp hết hàng"));
            pn_product_stock.setBackground(Theme.NEUTRAL);
        } else {
            pn_product_stock.setVisible(false);
        }
        
        pn_product_state.add(pn_product_stock);
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        LocalDate today_date = LocalDate.now();      
        LocalDate product_expiry = LocalDate.parse(sdf.format(product.get_expiry()));
        boolean is_nearexpiry = !product_expiry.isAfter(today_date.plusDays(30));
        boolean is_pastexpiry = !product_expiry.isAfter(today_date);
        
        if (is_pastexpiry) {
            pn_product_state.add(Box.createRigidArea(new Dimension(5, 0)));
            pn_product_expiry.add(new JLabel("Đã hết hạn"));
            pn_product_expiry.setBackground(Theme.NEGATIVE);
        } else if (is_nearexpiry) {
            pn_product_state.add(Box.createRigidArea(new Dimension(5, 0)));
            pn_product_expiry.add(new JLabel("Sắp hết hạn"));
            pn_product_expiry.setBackground(Theme.NEUTRAL);
        } else {
            pn_product_expiry.setVisible(false);
        }
        
        pn_product_state.add(pn_product_expiry);
        
        setLayout(new BorderLayout());
        add(lb_product_name, BorderLayout.CENTER);
        add(pn_product_state, BorderLayout.EAST);
    }
}