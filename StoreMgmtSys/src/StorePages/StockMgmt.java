package StorePages;

import Addon.ReadOnlyTableModel;
import Addon.TableUtils;
import StoreMgmtSys.Data;
import ThemedContainer.CardPanel;
import ThemedContainer.ColoredButton;
import ThemedContainer.Theme;
import java.awt.Color;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;

public class StockMgmt extends JPanel {
    protected Data data = null;
    private static int tb_stock_selected_row = 0;
    
    public StockMgmt(Data data) {
        this.data = data;
        init_components();
        
        view_table();
    }
    
    private void view_table() {
        
    }
    
    private void tb_stock_mouse_clicked(MouseEvent event) {
        tb_stock_selected_row = this.tb_stock.getSelectedRow();
    }
    
    private void tb_stock_key_released(KeyEvent event) {
        tb_stock_selected_row = this.tb_stock.getSelectedRow();
    }
    
    public void reset() {
        
    }
    
    private void init_components() {
        // Object initialization
        
        lb_title = new JLabel("Tồn kho & cảnh báo");
        lb_title.setFont(Theme.FNT_TITLE);
        
        lb_description = new JLabel("Ngưỡng chậm bán: 30 ngày, cảnh báo hạn dùng: 30 ngày (đổi trong Cài đặt)");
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
                .addComponent(btn_import)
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
