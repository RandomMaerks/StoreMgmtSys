package StorePages;

import Addon.ReadOnlyTableModel;
import Addon.TableUtils;
import Entities.Product;
import StoreMgmtSys.Data;
import ThemedContainer.CardPanel;
import ThemedContainer.ColoredButton;
import ThemedContainer.Theme;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;

public class StockMgmt extends JPanel {
    protected Data data = null;
    private static int tb_stock_selected_row = 0;
    
    public StockMgmt(Data data) {
        this.data = data;
        init_components();
        
        update_description();
        view_table();
        calculate_data();
    }
    
    private void view_table() {
        DefaultTableModel model = (DefaultTableModel) this.tb_stock.getModel();
        model.setNumRows(0);
        for (Product p : data.product_list) {
            String stock_warning = null, expiry_warning = null;
            
            if (p.is_out_of_stock()) {
                stock_warning = "Hết hàng";
            } else if (p.is_running_low()) {
                stock_warning = "Sắp hết hàng";
            } else {}

            if (p.is_past_expiry(data.get_date())) {
                expiry_warning = "Hết hạn";
            } else if (p.is_near_expiry(data.get_date(), data.config.get_warning_nearexpiry())) {
                expiry_warning = "Sắp hết hạn";
            } else {}
            
            String final_warning = "Bình thường";
            if (stock_warning != null && expiry_warning != null) {
                final_warning = stock_warning + ", " + expiry_warning;
            } else {
                if (stock_warning != null) final_warning = stock_warning;
                else if (expiry_warning != null) final_warning = expiry_warning;
            }
            
            model.addRow(new Object[] {
                p.get_name(),
                p.get_id(),
                p.get_quantity(),
                Theme.parse_currency(p.get_total_stock()),
                p.get_latest_sold_string(),
                p.get_expiry_string(),
                final_warning
            });
        }
        TableUtils.adjust_table_height(tb_stock);
        
        try {
            tb_stock.setRowSelectionInterval(tb_stock_selected_row, tb_stock_selected_row);
        } catch (IllegalArgumentException e) { }
    }
    
    public void set_stock_total(int amount) { pn_stock_total.set_data(Theme.parse_currency(amount)); }
    public void set_slowmoving(int amount) { pn_slowmoving.set_data(amount + ""); }
    public void set_runninglow(int amount) { pn_runninglow.set_data(amount + ""); }
    public void set_nearexpiry(int amount) { pn_nearexpiry.set_data(amount + ""); }
    
    private void calculate_data() {
        int stock_total = 0;
        int prod_slowmoving = 0;
        int prod_runninglow = 0;
        int prod_nearexpiry = 0;
        
        for (Product p : data.product_list) {
            stock_total += p.get_total_stock();
            
            boolean is_nearexpiry = p.is_near_expiry(data.get_date(), data.config.get_warning_nearexpiry());
            boolean is_runninglow = p.is_running_low();
            boolean is_slowmoving = p.is_slow_moving(data.get_date(), data.config.get_warning_slowmoving());
            
            if (is_runninglow) { prod_runninglow++; }
            if (is_nearexpiry) { prod_nearexpiry++; }
            if (is_slowmoving) { prod_slowmoving++; }
        }
        
        set_stock_total(stock_total);
        set_runninglow(prod_runninglow);
        set_slowmoving(prod_slowmoving);
        set_nearexpiry(prod_nearexpiry);
    }
    
    private void update_description() {
        int warning_slowmoving = data.config.get_warning_slowmoving();
        int warning_nearexpiry = data.config.get_warning_nearexpiry();
        lb_description.setText(
            "Ngưỡng chậm bán: " + warning_slowmoving + " ngày, "
            + "cảnh báo hạn dùng: " + warning_nearexpiry + " ngày (đổi trong Cài đặt)"
        );
    }
    
    private void tb_stock_mouse_clicked(MouseEvent event) {
        tb_stock_selected_row = this.tb_stock.getSelectedRow();
    }
    
    private void tb_stock_key_released(KeyEvent event) {
        tb_stock_selected_row = this.tb_stock.getSelectedRow();
    }
    
    public void set_callback_on_btn_import_clicked(Runnable callback) {
        btn_import.addActionListener(e -> callback.run());
    }
    
    public void reset() {
        update_description();
        view_table();
        calculate_data();
    }
    
    private void init_components() {
        // Object initialization
        
        lb_title = new JLabel("Tồn kho & cảnh báo");
        lb_title.setFont(Theme.FNT_TITLE);
        
        lb_description = new JLabel("Ngưỡng chậm bán: 0 ngày, cảnh báo hạn dùng: 0 ngày (đổi trong Cài đặt)");
        lb_description.setForeground(Theme.CLR_PRIMARY);
        
        btn_import = new ColoredButton("Nhập thêm", Theme.CLR_PRIMARY, Color.WHITE);
        
        pn_stock_total = new CardPanel(Color.WHITE, Theme.POSITIVE, "Tổng giá trị tồn kho", "0đ");
        pn_runninglow = new CardPanel(Color.WHITE, Theme.NEUTRAL, "Sắp hết / hết hàng", "0");
        pn_slowmoving = new CardPanel(Color.WHITE, Theme.NEUTRAL, "Chậm bán", "0");
        pn_nearexpiry = new CardPanel(Color.WHITE, Theme.NEUTRAL, "Sắp hết hạn / đã hết hạn", "0");
        
        pn_statistics = new JPanel();
        
        tb_stock = new JTable(
            new ReadOnlyTableModel(
                new String[] {
                    "Sản phẩm",
                    "Mã",
                    "Tồn kho",
                    "Giá trị tồn",
                    "Bán gần nhất",
                    "Hạn gần nhất",
                    "Cảnh báo"
                },
                0
            )
        );
        tb_stock.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                tb_stock_mouse_clicked(event);
            }
        });
        tb_stock.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent event) {
                tb_stock_key_released(event);
            }
        });
        tb_stock.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        
        DefaultTableColumnModel tbcm_products = (DefaultTableColumnModel) tb_stock.getColumnModel();
        tbcm_products.getColumn(0).setPreferredWidth(150);
        tbcm_products.getColumn(6).setPreferredWidth(150);
        
        TableUtils.set_cell_padding(tb_stock, Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT);
        
        sp_table_stock = new JScrollPane();
        sp_table_stock.setViewportView(tb_stock);
        
        // Statistics panel setup
        
        GroupLayout gl_statistics = new GroupLayout(pn_statistics);
        pn_statistics.setLayout(gl_statistics);
        gl_statistics.setAutoCreateGaps(true);
        
        gl_statistics.setHorizontalGroup(
            gl_statistics.createSequentialGroup()
            .addGroup(gl_statistics.createParallelGroup()
                .addComponent(pn_stock_total, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pn_slowmoving, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            )
            .addGroup(gl_statistics.createParallelGroup()
                .addComponent(pn_runninglow, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pn_nearexpiry, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            )
        );
        gl_statistics.setVerticalGroup(
            gl_statistics.createSequentialGroup()
            .addGroup(gl_statistics.createParallelGroup()
                .addComponent(pn_stock_total)
                .addComponent(pn_runninglow)
            )
            .addGroup(gl_statistics.createParallelGroup()
                .addComponent(pn_slowmoving)
                .addComponent(pn_nearexpiry)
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
                .addComponent(lb_description)
                .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
                .addComponent(btn_import)
            )
            .addComponent(pn_statistics)
            .addComponent(sp_table_stock)
        );
        gl_main.setVerticalGroup(
            gl_main.createSequentialGroup()
            .addComponent(lb_title)
            .addGroup(gl_main.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_description)            
                .addComponent(btn_import, 30, 30, 30)
            )
            .addComponent(pn_statistics)
            .addComponent(sp_table_stock)
        );
    }
    
    private JLabel lb_title;
    private JLabel lb_description;
    private ColoredButton btn_import;
    private JPanel pn_statistics;
    private CardPanel pn_stock_total;
    private CardPanel pn_runninglow;
    private CardPanel pn_slowmoving;
    private CardPanel pn_nearexpiry;
    private JTable tb_stock;
    private JScrollPane sp_table_stock;
}
