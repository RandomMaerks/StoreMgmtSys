package ProductMgmt;

import Entities.Product;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import javax.swing.table.DefaultTableModel;
import java.util.logging.Logger;

public class ProductMgmt extends JFrame {
    List<Product> product_list = new ArrayList<>();
    private static int selected_row = 0;
    private static boolean is_row_selected = false;
    
    JPanel panel;
    private static final Logger logger = Logger.getLogger(ProductMgmt.class.getName());
    
    public ProductMgmt() {
        init_components();
        
        product_list.add(new Product("0000001", "260300001", "Bánh mỳ Anh Đức", 15000, 10000, 30, "Đang bán"));
        product_list.add(new Product("0000002", "260300002", "Bánh rán Bảo Bảo", 13900, 6999, 53, "Đang bán"));
        product_list.add(new Product("0000003", "260300003", "Bánh tráng trộn Ngọc Ánh", 20000, 18000, 100, "Đang bán"));
        product_list.add(new Product("0000004", "260300004", "Khoai tây Ngọc Trung", 25290, 12298, 25, "Đang bán"));
        product_list.add(new Product("0000005", "260300005", "Nem cuộn Văn Tuyên", 17999, 7999, 26, "Đang bán"));
        product_list.add(new Product("0000006", "260300006", "Nem chua Anh Đức", 5499, 2000, 219, "Đang bán"));
        product_list.add(new Product("0000007", "260300007", "Chả cá Bảo Bảo", 17000, 8000, 41, "Đang bán"));
        product_list.add(new Product("0000008", "260300008", "Thịt bò Ngọc Trung", 15000, 12000, 45, "Đang bán"));
        product_list.add(new Product("0000009", "260300009", "Kem tràng tiền Ngọc Ánh", 35000, 30000, 37, "Đang bán"));
        product_list.add(new Product("0000010", "260300010", "Xúc xích lắc Văn Tuyên", 22000, 13000, 123, "Đang bán"));
        
        activate_text_field(false);
        
        view_selected_row_data();
        view_table();
    }
    
    public void view_selected_row_data() {
        Product p = product_list.get(selected_row);
        
        this.tf_prod_name.setText(p.get_name());
        this.tf_prod_id.setText(p.get_id());
        this.tf_prod_barcode.setText(p.get_barcode());
        this.tf_prod_selling_price.setText("" + p.get_selling_price());
        this.tf_prod_purchase_price.setText("" + p.get_purchase_price());
        this.tf_prod_quantity.setText("" + p.get_quantity());
        this.tf_prod_status.setText(p.get_status());
        
        activate_edit_buttons(false);
    }
    
    private void view_table() {      
        DefaultTableModel model = (DefaultTableModel) this.tb_products.getModel();
        model.setNumRows(0);
        int n = 1;
        for (Product x : product_list) {
            model.addRow(new Object[] {
                n++,
                x.get_id(),
                x.get_barcode(),
                x.get_name(),
                String.format("%,d VND", x.get_selling_price()).replace(",", "."),
                String.format("%,d VND", x.get_purchase_price()).replace(",", "."),
                x.get_quantity(),
                x.get_status()
            });
        }
        
        try {
            tb_products.setRowSelectionInterval(selected_row, selected_row);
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
    }
    
    private Product get_selected_product() {
        String id = this.tf_prod_id.getText();
        String name = this.tf_prod_name.getText();        
        String barcode = this.tf_prod_barcode.getText();
        int selling_price = Integer.valueOf(this.tf_prod_selling_price.getText());
        int purchase_price = Integer.valueOf(this.tf_prod_purchase_price.getText());
        int quantity = Integer.valueOf(this.tf_prod_quantity.getText());
        String status = this.tf_prod_status.getText();

        return new Product(id, barcode, name, selling_price, purchase_price, quantity, status);
    }
    
    private void btn_edit_clicked(ActionEvent event) {
        activate_edit_buttons(true);
    }
    
    private void btn_save_clicked(ActionEvent event) {
        Product new_product = get_selected_product();

        if (!is_row_selected) { product_list.add(new_product); }
        else { product_list.set(selected_row, new_product); }
        is_row_selected = false;
        
        view_selected_row_data();
        view_table();
        
        activate_text_field(false);
    }
    
    private void tb_products_mouse_clicked(MouseEvent event) {
        selected_row = this.tb_products.getSelectedRow();
        is_row_selected = true;
        view_selected_row_data();
    }
    
    private void tb_products_key_released(KeyEvent event) {
        selected_row = this.tb_products.getSelectedRow();
        is_row_selected = true;
        view_selected_row_data();
    }
    
    private void btn_add_clicked(ActionEvent event) {
        Product new_product = new Product();
        product_list.add(new_product);
        selected_row = product_list.size() - 1;
        is_row_selected = true;
        view_table();
        
        this.tf_prod_name.setText("");
        this.tf_prod_id.setText("");
        this.tf_prod_barcode.setText("");
        this.tf_prod_selling_price.setText("");
        this.tf_prod_purchase_price.setText("");
        this.tf_prod_quantity.setText("");
        this.tf_prod_status.setText("");
        
        activate_edit_buttons(true);
    }
    
    private void btn_cancel_clicked(ActionEvent event) {
        view_selected_row_data();
    }
    
    private void btn_delete_clicked(ActionEvent event) {
        Product target_product = get_selected_product();
        String tprod_name = target_product.get_name();
        
        UIManager.put("op_delete_warning.messageFont", new FontUIResource(
            new Font("Segoe UI", Font.BOLD, 20)
        ));
        int option = op_delete_warning.showConfirmDialog(
            panel,
            "Bạn có muốn xoá sản phẩm '" + tprod_name + "' không?",
            "Xoá sản phẩm",
            op_delete_warning.YES_NO_OPTION
        );
        
        if (option == op_delete_warning.YES_NO_OPTION) {
            product_list.remove(selected_row);
            if (selected_row > product_list.size() - 1) selected_row--;
            if (selected_row < 0) selected_row = 0;
            
            view_selected_row_data();
            view_table();
        }
    }
    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ProductMgmt().setVisible(true)
        );
    }
    
    // <editor-fold defaultstate="collapsed" desc="UI component initialization">  
    @SuppressWarnings("unchecked")
    private void init_components() {
        // Window settings
        
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Chương trình quản lý hàng hoá");
        setMinimumSize(new java.awt.Dimension(700, 500));
        
        // Object initialization    
        
        pn_search = new JPanel();
        pn_search.setBackground(Color.LIGHT_GRAY);
        
        lb_title = new JLabel("Hàng hoá & danh mục");
        lb_title.setFont(new java.awt.Font("Segoe UI", 1, 24));
        
        lb_search = new JLabel("Tìm kiếm:");
        
        lb_prod_name = new JLabel("Tên sản phẩm");
        lb_prod_id = new JLabel("Mã sản phẩm");
        lb_prod_barcode = new JLabel("Mã vạch");
        lb_prod_selling_price = new JLabel("Giá bán (VND)");
        lb_prod_purchase_price = new JLabel("Giá nhập (VND)");
        lb_prod_quantity = new JLabel("Tồn kho");
        lb_prod_status = new JLabel("Trạng thái");
        
        tf_prod_name = new JTextField();
        tf_prod_id = new JTextField();
        tf_prod_barcode = new JTextField();
        tf_prod_selling_price = new JTextField();
        tf_prod_purchase_price = new JTextField();
        tf_prod_quantity = new JTextField();
        tf_prod_status = new JTextField();
        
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
        
        tb_products = new JTable();
        tb_products.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String[] {
                "STT",
                "Mã sản phẩm",
                "Mã vạch",
                "Tên sản phẩm",
                "Giá bán",
                "Giá nhập",
                "Tồn kho",
                "Trạng thái"
            }
        ));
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
        tb_products.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        
        sp_table_product = new JScrollPane();
        sp_table_product.setViewportView(tb_products);
        
        op_delete_warning = new JOptionPane();
        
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
        
        GroupLayout gl_main = new GroupLayout(getContentPane());
        getContentPane().setLayout(gl_main);
        gl_main.setAutoCreateGaps(true);
        gl_main.setAutoCreateContainerGaps(true);
        
        gl_main.setHorizontalGroup(
            gl_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_title)
            .addComponent(pn_search)
            .addComponent(sp_table_product)
        );
        gl_main.setVerticalGroup(
            gl_main.createSequentialGroup()
            .addComponent(lb_title)
            .addComponent(pn_search)
            .addComponent(sp_table_product)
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
    private JTextField tf_prod_name;
    private JTextField tf_prod_id;
    private JTextField tf_prod_barcode;
    private JTextField tf_prod_selling_price;
    private JTextField tf_prod_purchase_price;
    private JTextField tf_prod_quantity;
    private JTextField tf_prod_status;
    private JButton btn_add;
    private JButton btn_edit;
    private JButton btn_save;
    private JButton btn_cancel;
    private JButton btn_delete;
    private JTable tb_products;
    private JScrollPane sp_table_product;
    private JOptionPane op_delete_warning;
    // </editor-fold>
}
