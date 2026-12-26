package StorePages;

import Addon.CalendarFrame;
import Addon.ReadOnlyTableModel;
import Addon.TableUtils;
import Entities.Product;
import StoreMgmtSys.Data;
import ThemedContainer.Theme;

import java.awt.Color;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;

public class ProductMgmt extends JPanel {
    protected Data data = null;
    private static int tb_prod_selected_row = 0;
    
    public ProductMgmt(Data data) {
        this.data = data;
        init_components();
        
        activate_text_field(false);
        
        view_selected_row_data();
        view_table();
    }
    
    private void view_selected_row_data() {
        try {
            Product p = data.product_list.get(tb_prod_selected_row);

            this.tf_prod_name.setText(p.get_name());
            this.tf_prod_id.setText(p.get_id());
            this.tf_prod_barcode.setText(p.get_barcode());
            this.tf_prod_selling_price.setText("" + p.get_selling_price());
            this.tf_prod_purchase_price.setText("" + p.get_purchase_price());
            this.tf_prod_quantity.setText("" + p.get_quantity());
            this.tf_prod_status.setText(p.get_status());
            this.tf_prod_unit.setText(p.get_unit());
            this.tf_prod_expiry.setText(p.get_expiry_string());
        } catch (IndexOutOfBoundsException e) {
            this.tf_prod_name.setText("");
            this.tf_prod_id.setText("");
            this.tf_prod_barcode.setText("");
            this.tf_prod_selling_price.setText("");
            this.tf_prod_purchase_price.setText("");
            this.tf_prod_quantity.setText("");
            this.tf_prod_status.setText("");
            this.tf_prod_unit.setText("");
            this.tf_prod_expiry.setText("");
        }
        
        activate_edit_buttons(false);
    }
    
    private void view_table() {      
        DefaultTableModel model = (DefaultTableModel) this.tb_products.getModel();
        model.setNumRows(0);
        for (Product p : data.product_list) {
            model.addRow(new Object[] {
                p.get_id(),
                p.get_barcode(),
                p.get_name(),
                Theme.parse_currency(p.get_selling_price()),
                Theme.parse_currency(p.get_purchase_price()),
                p.get_quantity(),
                p.get_status()
            });
        }
        TableUtils.adjust_table_height(tb_products);
        
        try {
            tb_products.setRowSelectionInterval(tb_prod_selected_row, tb_prod_selected_row);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }
    
    private void activate_edit_buttons(boolean checked) {
        activate_text_field(checked);
        
        this.btn_save.setEnabled(checked);
        this.btn_cancel.setEnabled(checked);
        
        this.btn_add.setEnabled(!checked);
        this.btn_edit.setEnabled(!checked);
    }
    
    private void activate_text_field(boolean checked) {
        this.tf_prod_name.setEditable(checked);
        this.tf_prod_id.setEditable(checked);
        this.tf_prod_barcode.setEditable(checked);
        this.tf_prod_selling_price.setEditable(checked);
        this.tf_prod_purchase_price.setEditable(checked);
        this.tf_prod_quantity.setEditable(checked);
        this.tf_prod_status.setEditable(checked);
        this.tf_prod_unit.setEditable(checked);
        this.btn_prod_expiry.setEnabled(checked);
    }
    
    private void set_selected_product_data(Product p) {
        p.set_id(this.tf_prod_id.getText());
        p.set_name(this.tf_prod_name.getText());        
        p.set_barcode(this.tf_prod_barcode.getText());
        p.set_selling_price(Integer.parseInt(this.tf_prod_selling_price.getText()));
        p.set_purchase_price(Integer.parseInt(this.tf_prod_purchase_price.getText()));
        p.set_quantity(Integer.parseInt(this.tf_prod_quantity.getText()));
        p.set_status(this.tf_prod_status.getText());
        p.set_unit(this.tf_prod_unit.getText());
        p.set_expiry(this.tf_prod_expiry.getText());
    }
    
    private void btn_edit_clicked(ActionEvent event) {
        activate_edit_buttons(true);
    }
    
    private void btn_save_clicked(ActionEvent event) {
        Product p = data.product_list.get(tb_prod_selected_row);
        set_selected_product_data(p);
        
        view_selected_row_data();
        view_table();
        
        activate_text_field(false);
    }
    
    private void tb_products_mouse_clicked(MouseEvent event) {
        tb_prod_selected_row = this.tb_products.getSelectedRow();
        view_selected_row_data();
    }
    
    private void tb_products_key_released(KeyEvent event) {
        tb_prod_selected_row = this.tb_products.getSelectedRow();
        view_selected_row_data();
    }
    
    private void btn_add_clicked(ActionEvent event) {
        Product new_product = new Product();
        data.product_list.add(new_product);
        tb_prod_selected_row = data.product_list.size() - 1;
        view_table();
        
        this.tf_prod_name.setText("");
        this.tf_prod_id.setText("");
        this.tf_prod_barcode.setText("");
        this.tf_prod_selling_price.setText("");
        this.tf_prod_purchase_price.setText("");
        this.tf_prod_quantity.setText("");
        this.tf_prod_status.setText("");
        this.tf_prod_unit.setText("");
        this.tf_prod_expiry.setText("");
        
        activate_edit_buttons(true);
    }
    
    private void btn_cancel_clicked(ActionEvent event) {
        view_selected_row_data();
    }
    
    private void btn_delete_clicked(ActionEvent event) {
        String tprod_name = this.tf_prod_name.getText();
        
        int option = JOptionPane.showConfirmDialog(
            this,
            "Bạn có muốn xoá sản phẩm '" + tprod_name + "' không?",
            "Xoá sản phẩm",
            JOptionPane.YES_NO_OPTION
        );
        
        if (option == JOptionPane.YES_NO_OPTION) {
            data.product_list.remove(tb_prod_selected_row);
            if (tb_prod_selected_row > data.product_list.size() - 1) tb_prod_selected_row--;
            if (tb_prod_selected_row < 0) tb_prod_selected_row = 0;
            
            view_selected_row_data();
            view_table();
        }
    }
    
    public void reset() {
        activate_text_field(false);        
        view_selected_row_data();
        view_table();
    }    
    
    // <editor-fold defaultstate="collapsed" desc="UI component initialization">  
    @SuppressWarnings("unchecked")
    private void init_components() {
        // Object initialization    
        
        pn_search = new JPanel();
        pn_search.setBackground(Color.LIGHT_GRAY);
        
        lb_title = new JLabel("Hàng hoá & danh mục");
        lb_title.setFont(Theme.FNT_TITLE);
        
        lb_search = new JLabel("Tìm kiếm:");
        
        lb_prod_name = new JLabel("Tên sản phẩm");
        lb_prod_id = new JLabel("Mã sản phẩm");
        lb_prod_barcode = new JLabel("Mã vạch");
        lb_prod_selling_price = new JLabel("Giá bán (VND)");
        lb_prod_purchase_price = new JLabel("Giá nhập (VND)");
        lb_prod_quantity = new JLabel("Tồn kho");
        lb_prod_status = new JLabel("Trạng thái");
        lb_prod_unit = new JLabel("Đơn vị (chai, thùng, kg,...)");
        lb_prod_expiry = new JLabel("Hạn dùng");
        
        tf_prod_name = new JTextField();
        tf_prod_id = new JTextField();
        tf_prod_barcode = new JTextField();
        tf_prod_selling_price = new JTextField();
        tf_prod_purchase_price = new JTextField();
        tf_prod_quantity = new JTextField();
        tf_prod_status = new JTextField();
        tf_prod_unit = new JTextField();
        
        tf_prod_expiry = new JTextField();
        tf_prod_expiry.setEditable(false);
        
        btn_prod_expiry = new JButton("Chọn ngày");
        btn_prod_expiry.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                JFrame fr_prod_expiry = new CalendarFrame(tf_prod_expiry);
                fr_prod_expiry.setVisible(true);
            }
        });
        
        btn_add = new JButton("Thêm mới");
        btn_add.addActionListener(this::btn_add_clicked);
        
        btn_edit = new JButton("Sửa");
        btn_edit.addActionListener(this::btn_edit_clicked);
        
        btn_save = new JButton("Lưu");
        btn_save.addActionListener(this::btn_save_clicked);
        
        btn_cancel = new JButton("Huỷ bỏ");
        btn_cancel.addActionListener(this::btn_cancel_clicked);
        
        btn_delete = new JButton("Xoá");
        btn_delete.addActionListener(this::btn_delete_clicked);
        
        tb_products = new JTable(
            new ReadOnlyTableModel(
                new String[] {
                    "Mã SP",
                    "Mã vạch",
                    "Tên sản phẩm",
                    "Giá bán",
                    "Giá nhập",
                    "Tồn",
                    "Trạng thái"
                },
                0
            )
        );
        tb_products.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                tb_products_mouse_clicked(event);
            }
        });
        tb_products.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent event) {
                tb_products_key_released(event);
            }
        });
        tb_products.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        
        DefaultTableColumnModel tbcm_products = (DefaultTableColumnModel) tb_products.getColumnModel();
        tbcm_products.getColumn(2).setPreferredWidth(130);
        
        TableUtils.set_cell_padding(tb_products, Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT);
        
        sp_table_products = new JScrollPane();
        sp_table_products.setViewportView(tb_products);
        
        // Search layout setup
        
        GroupLayout gl_search = new GroupLayout(pn_search);
        pn_search.setLayout(gl_search);
        gl_search.setAutoCreateGaps(true);
        gl_search.setAutoCreateContainerGaps(true);
        
        gl_search.setHorizontalGroup(
            gl_search.createParallelGroup(GroupLayout.Alignment.LEADING)
            // "Tìm kiếm" text label
            .addComponent(lb_search)
                    
            // Product details
            .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(gl_search.createSequentialGroup()
                    .addComponent(lb_prod_name)
                    .addComponent(tf_prod_name)
                )
                .addGroup(gl_search.createSequentialGroup()
                    .addGroup(gl_search.createSequentialGroup()
                        .addGroup(gl_search.createParallelGroup()
                            .addComponent(lb_prod_id)
                            .addComponent(lb_prod_barcode)
                        )
                        .addGroup(gl_search.createParallelGroup()
                            .addComponent(tf_prod_id)
                            .addComponent(tf_prod_barcode)
                        )
                    )
                    .addGroup(gl_search.createSequentialGroup()
                        .addGroup(gl_search.createParallelGroup()
                            .addComponent(lb_prod_selling_price)
                            .addComponent(lb_prod_purchase_price)
                        )
                        .addGroup(gl_search.createParallelGroup()
                            .addComponent(tf_prod_selling_price)
                            .addComponent(tf_prod_purchase_price)
                        )
                    )
                    .addGroup(gl_search.createSequentialGroup()
                        .addGroup(gl_search.createParallelGroup()
                            .addComponent(lb_prod_quantity)
                            .addComponent(lb_prod_status)
                        )
                        .addGroup(gl_search.createParallelGroup()
                            .addComponent(tf_prod_quantity)
                            .addComponent(tf_prod_status)
                        )
                    )
                )
                .addGroup(gl_search.createSequentialGroup()
                    .addComponent(lb_prod_unit)
                    .addComponent(tf_prod_unit)
                    .addComponent(lb_prod_expiry)
                    .addComponent(tf_prod_expiry)
                    .addComponent(btn_prod_expiry)
                )
            )
                    
            // Action buttons
            .addGroup(gl_search.createSequentialGroup()
                .addComponent(btn_add)
                .addComponent(btn_edit)
                .addComponent(btn_save)
                .addComponent(btn_cancel)
                .addComponent(btn_delete)
            )
        );
        gl_search.setVerticalGroup(
            gl_search.createSequentialGroup()
            // "Tìm kiếm" text label
            .addComponent(lb_search)
                    
            // Product details
            .addGroup(gl_search.createSequentialGroup()
                .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_prod_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_prod_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )
                .addGroup(gl_search.createParallelGroup()
                    .addGroup(gl_search.createSequentialGroup()
                        .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                            .addComponent(lb_prod_id, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_prod_id, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        )
                        .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                            .addComponent(lb_prod_barcode, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_prod_barcode, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        )
                    )
                    .addGroup(gl_search.createSequentialGroup()
                        .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                            .addComponent(lb_prod_selling_price, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_prod_selling_price, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        )
                        .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                            .addComponent(lb_prod_purchase_price, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_prod_purchase_price, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        )
                    )
                    .addGroup(gl_search.createSequentialGroup()
                        .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                            .addComponent(lb_prod_quantity, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_prod_quantity, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        )
                        .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                            .addComponent(lb_prod_status, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_prod_status, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        )
                    )
                )
                .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_prod_unit, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_prod_unit, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(lb_prod_expiry, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_prod_expiry, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_prod_expiry, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )
            )
                
            // Action buttons
            .addGroup(gl_search.createParallelGroup()
                .addComponent(btn_add)
                .addComponent(btn_edit)
                .addComponent(btn_save)
                .addComponent(btn_cancel)
                .addComponent(btn_delete)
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
            .addComponent(pn_search)
            .addComponent(sp_table_products)
        );
        gl_main.setVerticalGroup(
            gl_main.createSequentialGroup()
            .addComponent(lb_title)
            .addComponent(pn_search)
            .addComponent(sp_table_products)
        );
    }
    // </editor-fold>
    
    // <editor-fold defaultstate="collapsed" desc="Variable declaration">
    private JPanel pn_search;      
    private JLabel lb_title;
    private JLabel lb_search;
    private JLabel lb_prod_name;
    private JLabel lb_prod_id;
    private JLabel lb_prod_barcode;
    private JLabel lb_prod_selling_price;
    private JLabel lb_prod_purchase_price;
    private JLabel lb_prod_quantity;
    private JLabel lb_prod_status;
    private JLabel lb_prod_unit;
    private JLabel lb_prod_expiry;
    private JTextField tf_prod_name;
    private JTextField tf_prod_id;
    private JTextField tf_prod_barcode;
    private JTextField tf_prod_selling_price;
    private JTextField tf_prod_purchase_price;
    private JTextField tf_prod_quantity;
    private JTextField tf_prod_status;
    private JTextField tf_prod_unit;
    private JTextField tf_prod_expiry;
    private JButton btn_prod_expiry;
    private JButton btn_add;
    private JButton btn_edit;
    private JButton btn_save;
    private JButton btn_cancel;
    private JButton btn_delete;
    private JTable tb_products;
    private JScrollPane sp_table_products;
    // </editor-fold>
}
