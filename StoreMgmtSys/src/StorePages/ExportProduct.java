package StorePages;

import Addon.ReadOnlyTableModel;
import Addon.TableUtils;
import Entities.Export;
import Entities.Product;
import StoreMgmtSys.Data;
import ThemedContainer.CardPanel;
import ThemedContainer.ColoredButton;
import ThemedContainer.Theme;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.event.*;
import java.util.Date;
import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;

public class ExportProduct extends JPanel {
    protected Data data = null;
    private static int tb_exp_selected_row = 0;
    
    public ExportProduct(Data data) {
        this.data = data;
        init_components();
        
        view_table();
    }
    
    private void view_table() {      
        DefaultTableModel model = (DefaultTableModel) this.tb_exports.getModel();
        model.setNumRows(0);
        for (Export e : data.export_list) {
            model.addRow(new Object[] {
                e.get_id(),
                e.get_date_string(),
                e.get_type(),
                e.get_reason(),
                e.get_product().get_name() + " x " + e.get_quantity(),
                Theme.parse_currency(e.get_total())
            });
        }
        TableUtils.adjust_table_height(tb_exports);
        
        try {
            tb_exports.setRowSelectionInterval(tb_exp_selected_row, tb_exp_selected_row);
        } catch (IllegalArgumentException e) {}
    }
    
    private void tb_exports_mouse_clicked(MouseEvent event) {
        tb_exp_selected_row = this.tb_exports.getSelectedRow();
    }
    
    private void tb_products_key_released(KeyEvent event) {
        tb_exp_selected_row = this.tb_exports.getSelectedRow();
    }
    
    private void btn_add_clicked(ActionEvent event) {
        get_product_names();
        cb_etc_type.setSelectedIndex(0);
        cb_etc_reason.setSelectedIndex(0);
        cb_etc_products.setSelectedIndex(0);
        spnr_quantity.setValue(1);
        tf_etc_note.setText("");
        lb_etc_warning.setVisible(false);
        
        cl_main.show(this, "TICKET");
    }
    
    private void cb_etc_products_selected(ActionEvent event) {
        if (cb_etc_products.getSelectedIndex() == 0) return;
        
        SpinnerNumberModel model = (SpinnerNumberModel) spnr_quantity.getModel();
        Product product = (Product) cb_etc_products.getSelectedItem();
        
        if (product == null) return;
        model.setMaximum(product.get_quantity());
    }
    
    private void btn_etc_cancel_clicked(ActionEvent event) {
        cl_main.show(this, "OVERVIEW");
    }
    
    private void btn_etc_save_clicked(ActionEvent event) {
        if (cb_etc_products.getSelectedIndex() == 0) {
            lb_etc_warning.setText("Vui lòng chọn sản phẩm.");
            lb_etc_warning.setVisible(true);
            return;
        }
        
        Product product = (Product) cb_etc_products.getSelectedItem();
        String type = (String) cb_etc_type.getSelectedItem();
        String reason = (String) cb_etc_reason.getSelectedItem();
        int quantity = (int) spnr_quantity.getValue();
        String note = tf_etc_note.getText();
        Date date = new Date();
        
        if (product.get_quantity() < quantity) {
            lb_etc_warning.setText("Sản phẩm không đủ tồn để xuất.");
            lb_etc_warning.setVisible(true);
            return;
        }
        
        Export new_export = new Export(date, type, reason, product, quantity);
        new_export.set_note(note);
        new_export.update_product();
        
        data.export_list.add(new_export);
        tb_exp_selected_row = data.export_list.size() - 1;
        view_table();
        
        cl_main.show(this, "OVERVIEW");
    }
    
    private void get_product_names() {
        cb_etc_products.removeAllItems();
        cb_etc_products.addItem("- Chọn sản phẩm -");
        for (int i = 0; i < data.product_list.size(); i++) {
            cb_etc_products.addItem(data.product_list.get(i));
        }
    }
    
    public void reset() {
        lb_etc_warning.setVisible(false);
        cl_main.show(this, "OVERVIEW");
        view_table();
    }
    
    @SuppressWarnings("unchecked")
    private void init_components() {
        /* MAIN IMPORT PAGE */
        
        // Object initialization
        
        lb_title = new JLabel("Xuất hàng");
        lb_title.setFont(Theme.FNT_TITLE);
        
        lb_description = new JLabel("Xuất huỷ (hỏng, hết hạn, hao hụt) và trả hàng nhà cung cấp");
        lb_description.setForeground(Theme.CLR_SUBTITLE);
        
        btn_add = new ColoredButton("Tạo phiếu xuất", Theme.CLR_PRIMARY, Color.WHITE);
        btn_add.addActionListener(this::btn_add_clicked);     
        
        tb_exports = new JTable(
            new ReadOnlyTableModel(
                new String[] {
                    "Phiếu",
                    "Thời gian",
                    "Loại",
                    "Lý do",
                    "Hàng hoá",
                    "Giá trị",
                },
                0
            )
        );        
        tb_exports.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                tb_exports_mouse_clicked(event);
            }
        });
        tb_exports.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent event) {
                tb_products_key_released(event);
            }
        });
        tb_exports.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        
        DefaultTableColumnModel tbcm_products = (DefaultTableColumnModel) tb_exports.getColumnModel();
        tbcm_products.getColumn(1).setPreferredWidth(100);
        tbcm_products.getColumn(4).setPreferredWidth(150);
        
        TableUtils.set_cell_padding(tb_exports, Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT);
        
        sp_table_exports = new JScrollPane();
        sp_table_exports.setViewportView(tb_exports);
        
        pn_overview = new JPanel();
        
        // Main layout setup
        
        GroupLayout gl_overview_main = new GroupLayout(pn_overview);
        pn_overview.setLayout(gl_overview_main);
        gl_overview_main.setAutoCreateGaps(true);
        gl_overview_main.setAutoCreateContainerGaps(true);
        
        gl_overview_main.setHorizontalGroup(
            gl_overview_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_title)
            .addGroup(gl_overview_main.createSequentialGroup()
                .addComponent(lb_description)
                .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
                .addComponent(btn_add)
            )
            .addComponent(sp_table_exports)
        );
        gl_overview_main.setVerticalGroup(
            gl_overview_main.createSequentialGroup()
            .addComponent(lb_title)
            .addGroup(gl_overview_main.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_description)
                .addComponent(btn_add, 30, 30, 30)
            )
            .addComponent(sp_table_exports)
        );
        
        
        /* EXPORT TICKET CREATOR PAGE */
        
        // Object initialization
        
        lb_etc_title = new JLabel("Tạo phiếu xuất hàng");
        lb_etc_title.setFont(Theme.FNT_TITLE);
        
        lb_etc_type = new JLabel("Loại phiếu");
               
        cb_etc_type = new JComboBox(
            new String[] {
                "Xuất huỷ",
                "Trả nhà cung cấp"
            }
        );
        
        lb_etc_reason = new JLabel("Lý do");
               
        cb_etc_reason = new JComboBox(
            new String[] {
                "Hết hạn sử dụng",
                "Hàng hỏng",
                "Hao hụt",
                "Khác"
            }
        );
        
        lb_etc_products = new JLabel("Chọn sản phẩm & số lượng xuất");
        
        cb_etc_products = new JComboBox();
        get_product_names();
        cb_etc_products.addActionListener(this::cb_etc_products_selected);
        
        spnr_quantity = new JSpinner(new SpinnerNumberModel(1, 1, 1, 1));
        
        lb_etc_note = new JLabel("Ghi chú");
        tf_etc_note = new JTextField();
        
        btn_etc_cancel = new JButton("Huỷ");
        btn_etc_cancel.addActionListener(this::btn_etc_cancel_clicked);
        
        btn_etc_save = new ColoredButton("Lưu phiếu nhập", Theme.CLR_PRIMARY, Color.WHITE);
        btn_etc_save.addActionListener(this::btn_etc_save_clicked);
        
        lb_etc_warning = new JLabel();
        lb_etc_warning.setForeground(Color.RED);
        
        pn_ticket_creator = new JPanel();
        
        // Main layout setup
        
        GroupLayout gl_etc_main = new GroupLayout(pn_ticket_creator);
        pn_ticket_creator.setLayout(gl_etc_main);
        gl_etc_main.setAutoCreateGaps(true);
        gl_etc_main.setAutoCreateContainerGaps(true);
        
        gl_etc_main.setHorizontalGroup(
            gl_etc_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_etc_title)
            .addGroup(gl_etc_main.createParallelGroup()
                .addComponent(lb_etc_type)
                .addComponent(cb_etc_type)
            )
            .addGroup(gl_etc_main.createParallelGroup()
                .addComponent(lb_etc_reason)
                .addComponent(cb_etc_reason)
            )
            .addGroup(gl_etc_main.createParallelGroup()
                .addComponent(lb_etc_products)
                .addGroup(gl_etc_main.createSequentialGroup()
                    .addComponent(cb_etc_products)
                    .addComponent(spnr_quantity)
                )
            )
            .addGroup(gl_etc_main.createParallelGroup()
                .addComponent(lb_etc_note)
                .addComponent(tf_etc_note)
            )
            .addGroup(gl_etc_main.createSequentialGroup()
                .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
                .addComponent(lb_etc_warning)
                .addComponent(btn_etc_cancel)
                .addComponent(btn_etc_save)
            )
        );
        gl_etc_main.setVerticalGroup(
            gl_etc_main.createSequentialGroup()
            .addComponent(lb_etc_title)
            .addGroup(gl_etc_main.createSequentialGroup()
                .addComponent(lb_etc_type)
                .addComponent(cb_etc_type, 30, 30, 30)
            )
            .addGroup(gl_etc_main.createSequentialGroup()
                .addComponent(lb_etc_reason)
                .addComponent(cb_etc_reason, 30, 30, 30)
            )
            .addGroup(gl_etc_main.createSequentialGroup()
                .addComponent(lb_etc_products)
                .addGroup(gl_etc_main.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(cb_etc_products, 30, 30, 30)
                    .addComponent(spnr_quantity, 30, 30, 30)
                )
            )
            .addGroup(gl_etc_main.createSequentialGroup()
                .addComponent(lb_etc_note)
                .addComponent(tf_etc_note, 30, 30, 30)
            )
            .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
            .addGroup(gl_etc_main.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(lb_etc_warning)
                .addComponent(btn_etc_cancel, 30, 30, 30)
                .addComponent(btn_etc_save, 30, 30, 30)
            )
        );
        
        
        /* COMBINED PANELS */
        
        cl_main = new CardLayout();
        
        setLayout(cl_main);
        add(pn_overview, "OVERVIEW");
        add(pn_ticket_creator, "TICKET");
        
        cl_main.show(this, "OVERVIEW");
    }
    
    // Export overview page
    private JPanel pn_overview;
    private JLabel lb_title;
    private JLabel lb_description;
    private JButton btn_add;
    private JTable tb_exports;
    private JScrollPane sp_table_exports;
    
    // Export receipt creator page
    private JPanel pn_ticket_creator;
    private JLabel lb_etc_title;
    private JLabel lb_etc_type;
    private JComboBox cb_etc_type;
    private JLabel lb_etc_reason;
    private JComboBox cb_etc_reason;
    private JLabel lb_etc_products;
    private JComboBox cb_etc_products;
    private JSpinner spnr_quantity;
    private JLabel lb_etc_note;
    private JTextField tf_etc_note;
    private JButton btn_etc_cancel;
    private JButton btn_etc_save;
    public JLabel lb_etc_warning;
    
    // Combined
    private CardLayout cl_main;
}