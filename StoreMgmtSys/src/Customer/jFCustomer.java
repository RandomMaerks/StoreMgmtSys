/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Customer;

import Entities.Product;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Admin
 */
public class jFCustomer extends JPanel {
    
    List<Customer> customer_list = new ArrayList<>();
    private static int selected_row = 0;
    private static boolean is_row_selected = false;
    
    public jFCustomer() {
        init_components();
        this.jPanelFindCustomer.setBackground(Color.LIGHT_GRAY);
        customer_list.add(new Customer("Trần Văn Thọ","0917552949",100,100000));
        customer_list.add(new Customer("Nguyễn Thọ Anh Đức","03925740237",200,100000));
        customer_list.add(new Customer("Nguyễn Gia Bảo","02739419596",100,100000));
        customer_list.add(new Customer("Đặng Ngọc Ánh","0649359393",100,100000));
        customer_list.add(new Customer("Phạm Văn Tuyên","052329429539",100,100000));
        customer_list.add(new Customer("Nguyễn Ngọc Trung","05482642929",100,-100000));
    
        activate_text_field(false);
        
        view_selected_row_data();
        view_table();
    }
    
    public void view_selected_row_data() {
        Customer c = customer_list.get(selected_row);
        
        this.tf_ctm_name.setText(c.get_name());
        this.tf_ctm_phone.setText(c.get_phone());
        this.tf_ctm_point.setText("" + p.get_point());
        this.tf_ctm_debts.setText("" + p.get_debts());

        
        activate_edit_buttons(false);
    }
    
    private void view_table() {      
        DefaultTableModel model = (DefaultTableModel) this.tb_customers.getModel();
        model.setNumRows(0);
        int n = 1;
        for (Customer x : customer_list) {
            model.addRow(new Object[] {
                n++,
                x.get_name(),
                x.get_phone(),
                x.get_point(),
                x.get_debts()
            });
        }
        try {
            tb_customers.setRowSelectionInterval(selected_row, selected_row);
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
        this.tf_ctm_name.setEditable(checked);
        this.tf_ctm_phone.setEditable(checked);
        this.tf_ctm_address.setEditable(checked);
        this.tf_ctm_birthday.setEditable(checked);
    }
    
    private Product get_selected_product() {
        String name = this.tf_ctm_name.getText();
        String phone = this.tf_ctm_phone.getText();        
        String address = this.tf_ctm_address.getText();
        String birthday = this.tf_ctm_birthday.getText();
        /*int selling_price = Integer.valueOf(this.tf_prod_selling_price.getText());
        int purchase_price = Integer.valueOf(this.tf_prod_purchase_price.getText());
        int quantity = Integer.valueOf(this.tf_prod_quantity.getText()); 
        String status = this.tf_prod_status.getText(); */

        return new Customer (name, phone, address, birthday);  ... 
    }
    // mai suẳ tiếp
    private void btn_edit_clicked(ActionEvent event) {
        activate_edit_buttons(true);
    }
    
    private void btn_save_clicked(ActionEvent event) {
        Customer new_customer = get_selected_customer();

        if (!is_row_selected) { customer_list.add(new_customer); }
        else { customer_list.set(selected_row, new_customer); }
        is_row_selected = false;
        
        view_selected_row_data();
        view_table();
        
        activate_text_field(false);
    }
    
    private void tb_customers_mouse_clicked(MouseEvent event) {
        selected_row = this.tb_customers.getSelectedRow();
        is_row_selected = true;
        view_selected_row_data();
    }
    
    private void tb_customers_key_released(KeyEvent event) {
        selected_row = this.tb_customers.getSelectedRow();
        is_row_selected = true;
        view_selected_row_data();
    }
   
    
    
    
    private void btn_add_clicked(ActionEvent event) {
        Customer new_customer = new Customer();
        customer_list.add(new_customer);
        selected_row = customer_list.size() - 1;
        is_row_selected = true;
        view_table();
        
        this.tf_ctm_name.setText("");
        this.tf_ctm_phone.setText("");
        this.tf_ctm_point.setText("");
        this.tf_ctm_debts.setText("");
        
        activate_edit_buttons(true);
    }
    
    private void btn_cancel_clicked(ActionEvent event) {
        view_selected_row_data();
    }
    
    
    
    
    
    
    
    private void init_components(){
        
        // Object initialization    
        
        pn_search = new JPanel();
        pn_search.setBackground(Color.LIGHT_GRAY);
        
        lb_title = new JLabel("Khách hàng & Tích điểm");
        lb_title.setFont(new java.awt.Font("Segoe UI", 1, 24));
        
        lb_search = new JLabel("Tìm kiếm:");
        
        lb_ctm_name = new JLabel("Tên khách hàng");
        lb_ctm_phone = new JLabel("Số điện thoại");
        lb_ctm_address = new JLabel("Địa chỉ");
        lb_ctm_birthday = new JLabel("Ngày sinh");
                
        tf_search = new JTextField();
        tf_ctm_name = new JTextField();
        tf_ctm_phone = new JTextField();
        tf_ctm_address = new JTextField();
        tf_ctm_birthday = new JTextField();
        
        
        btn_add = new JButton("Thêm mới");
        btn_add.addActionListener(this::btn_add_clicked);
        
        btn_save = new JButton("Lưu");
        btn_save.addActionListener(this::btn_save_clicked);
        
        btn_cancel = new JButton("Huỷ bỏ");
        btn_cancel.addActionListener(this::btn_cancel_clicked);
        
        btn_history = new JButton("Lịch sử");
        btn_history.addActionListener(this::btn_history_clicked);
        
        btn_edit = new JButton("Sửa");
        btn_edit.addActionListener(this::btn_edit_clicked);
        
        btn_delete = new JButton("Xoá");
        btn_delete.addActionListener(this::btn_delete_clicked);
        
        tb_customers = new JTable();
        tb_customers.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String[] {
                "STT",
                "Họ tên",
                "Điện thoại",
                "Hạng",
                "Số đơn",
                "Tổng chi tiêu",
                "Điểm",
                "Công nợ"
            }
        ));
    
    
        tb_customers.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                tb_customers_mouse_clicked(event);
            }
        });
        tb_customers.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent event) {
                tb_customers_key_released(event);
            }
        });
        tb_customers.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        
        ctm_table_customer = new JScrollPane();
        ctm_table_customer.setViewportView(tb_customers);
        
        
        // Search layout setup
        
         GroupLayout gl_search = new GroupLayout(pn_search);
         
        pn_search.setLayout(gl_search);
        gl_search.setAutoCreateGaps(true);
        gl_search.setAutoCreateContainerGaps(true);
        
         gl_search.setHorizontalGroup(
            gl_search.createParallelGroup(GroupLayout.Alignment.LEADING)
            // "Tìm kiếm" text label
            .addComponent(lb_search)
                    
            // Customer details
            .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(gl_search.createSequentialGroup()
                    .addComponent(lb_ctm_name)
                    .addComponent(tf_ctm_name)
                )
                .addGroup(gl_search.createSequentialGroup()
                    .addGroup(gl_search.createSequentialGroup()
                        .addGroup(gl_search.createParallelGroup()
                            .addComponent(lb_ctm_name)
                            .addComponent(lb_ctm_phone)
                        )
                        .addGroup(gl_search.createParallelGroup()
                            .addComponent(tf_ctm_name)
                            .addComponent(tf_ctm_phone)
                        )
                    )
                    /*.addGroup(gl_search.createSequentialGroup()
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
                    ) */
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
                    .addComponent(lb_ctm_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_ctm_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )
                .addGroup(gl_search.createParallelGroup()
                    .addGroup(gl_search.createSequentialGroup()
                        .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                            .addComponent(lb_ctm_phone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_ctm_phone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        )
                        .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                            .addComponent(lb_ctm_address, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_ctm_address, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        )
                        .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                            .addComponent(lb_ctm_birthday, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_ctm_birthday, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                    /*.addGroup(gl_search.createSequentialGroup()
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
                        /*.addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                            .addComponent(lb_ctm_status, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_prod_status, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        ) */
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
        
        gl_search.setVerticalGroup(
            gl_search.createSequentialGroup()
            // "Tìm kiếm" text label
            .addComponent(lb_search)
                    
            // Product details
            .addGroup(gl_search.createSequentialGroup()
                .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_ctm_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_ctm_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )
                .addGroup(gl_search.createParallelGroup()
                    .addGroup(gl_search.createSequentialGroup()
                        .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                            .addComponent(lb_ctm_phone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_ctm_phone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        )
                        .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                            .addComponent(lb_ctm_permission_level, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_ctm_permission_level, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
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
        
        GroupLayout gl_main = new GroupLayout(this);
        setLayout(gl_main);
        gl_main.setAutoCreateGaps(true);
        gl_main.setAutoCreateContainerGaps(true);
        
        gl_main.setHorizontalGroup(
            gl_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_title)
            .addComponent(pn_search)
            .addComponent(ctm_table_customer)
        );
        gl_main.setVerticalGroup(
            gl_main.createSequentialGroup()
            .addComponent(lb_title)
            .addComponent(pn_search)
            .addComponent(ctm_table_customer)
        );                
                        
                        
                        
                        
                        
                        
                        
    }   
    
        
        
    // <editor-fold defaultstate="collapsed" desc="Variable declaration">
    private JPanel pn_search;
    private JPanel jPanelFindCustomer;
    private JLabel lb_title;
    private JLabel lb_search;
    private JLabel lb_ctm_name;
    private JLabel lb_ctm_phone;
    private JLabel lb_ctm_address;
    private JLabel lb_ctm_birthday;
    
    private JTextField tf_search;
    private JTextField tf_ctm_name;
    private JTextField tf_ctm_phone;
    private JTextField tf_ctm_point;
    private JTextField tf_ctm_debts;
    private JTextField tf_ctm_address;
    private JTextField tf_ctm_birthday;
    
    
    private JButton btn_add;
    private JButton btn_edit;
    private JButton btn_save;
    private JButton btn_cancel;
    private JButton btn_delete;
    
    private JTable tb_customers;
    private JScrollPane ctm_table_customer;
    // </editor-fold>
        
        
}
