package StorePages;

import Accounts.Customer;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;

import java.util.ArrayList;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CustomerMgmt extends JPanel {
    ArrayList<Customer> customer_list = new ArrayList<>();
    private static int selected_row = 0;
    
    public CustomerMgmt() {
        init_components();
        
        customer_list.add(new Customer("Trần Văn Thọ", "0917552949"));
        customer_list.add(new Customer("Nguyễn Thọ Anh Đức", "0392574023"));
        customer_list.add(new Customer("Nguyễn Gia Bảo", "0273941959"));
        customer_list.add(new Customer("Đặng Ngọc Ánh", "0649359393"));
        customer_list.add(new Customer("Phạm Văn Tuyên", "0523294295"));
        customer_list.add(new Customer("Nguyễn Ngọc Trung", "0548264292"));
    
        activate_text_field(false);
        
        view_selected_row_data();
        view_table();
    }
    
    public void view_selected_row_data() {
        try {
            Customer c = customer_list.get(selected_row);

            this.tf_cust_name.setText(c.get_name());
            this.tf_cust_phone.setText(c.get_phone());
            this.tf_cust_address.setText(c.get_address());
            this.tf_cust_birthday.setText(c.get_birthday());
        } catch (IndexOutOfBoundsException e) {
            this.tf_cust_name.setText("");
            this.tf_cust_phone.setText("");
            this.tf_cust_address.setText("");
            this.tf_cust_birthday.setText("");
        }
        
        activate_edit_buttons(false);
    }
    
    private void view_table() {      
        DefaultTableModel model = (DefaultTableModel) this.tb_customers.getModel();
        model.setNumRows(0);
        int n = 1;
        for (Customer c : customer_list) {
            model.addRow(new Object[] {
                n++,
                c.get_name(),
                c.get_phone(),
                c.get_rank(),
                c.get_invoice_count(),
                String.format("%,d VND", c.get_total_spending()).replace(",", "."),
                c.get_points(),
                c.get_debts()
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
        this.tf_cust_name.setEditable(checked);
        this.tf_cust_phone.setEditable(checked);
        this.tf_cust_address.setEditable(checked);
        this.tf_cust_birthday.setEditable(checked);
    }
    
    private Customer get_selected_customer() {
        String name = this.tf_cust_name.getText();
        String phone = this.tf_cust_phone.getText();
        String address = this.tf_cust_address.getText();
        String birthday = this.tf_cust_birthday.getText();

        return new Customer(name, phone, address, birthday);
    }
    
    private void tb_customers_mouse_clicked(MouseEvent event) {
        selected_row = this.tb_customers.getSelectedRow();
        view_selected_row_data();
    }
    
    private void tb_customers_key_released(KeyEvent event) {
        selected_row = this.tb_customers.getSelectedRow();
        view_selected_row_data();
    }
   
    private void btn_add_clicked(ActionEvent event) {
        Customer new_customer = new Customer();
        customer_list.add(new_customer);
        selected_row = customer_list.size() - 1;
        view_table();
        
        this.tf_cust_name.setText("");
        this.tf_cust_phone.setText("");
        this.tf_cust_address.setText("");
        this.tf_cust_birthday.setText("");
        
        activate_edit_buttons(true);
    }
    
    private void btn_edit_clicked(ActionEvent event) {
        activate_edit_buttons(true);
    }
    
    private void btn_save_clicked(ActionEvent event) {
        Customer new_customer = get_selected_customer();

        customer_list.set(selected_row, new_customer);
        
        view_selected_row_data();
        view_table();
        
        activate_text_field(false);
    }
    
    private void btn_cancel_clicked(ActionEvent event) {
        view_selected_row_data();
    }
    
    private void btn_delete_clicked(ActionEvent event) {
        Customer target_customer = get_selected_customer();
        String tcust_name = target_customer.get_name();
        
        int option = JOptionPane.showConfirmDialog(
            this,
            "Bạn có muốn xoá khách hàng '" + tcust_name + "' không?",
            "Xoá khách hàng",
            JOptionPane.YES_NO_OPTION
        );
        
        if (option == JOptionPane.YES_NO_OPTION) {
            customer_list.remove(selected_row);
            if (selected_row > customer_list.size() - 1) selected_row--;
            if (selected_row < 0) selected_row = 0;
            
            view_selected_row_data();
            view_table();
        }
    }
    
    private void btn_history_clicked(ActionEvent event) {
        
    }
    
    // <editor-fold defaultstate="collapsed" desc="UI component initialization">  
    @SuppressWarnings("unchecked")
    private void init_components() {
        Color clr_primary = new Color(20, 98, 57);
        Color clr_secondary = new Color(131, 153, 58);
        
        Font fnt_title = new Font("Segoe UI", Font.BOLD, 24);
        Font fnt_subtitle = new Font("Segoe UI", Font.BOLD, 16);
        
        // Object initialization    
        
        pn_search = new JPanel();
        pn_search.setBackground(Color.LIGHT_GRAY);
        
        lb_title = new JLabel("Khách hàng & Tích điểm");
        lb_title.setFont(fnt_title);
        
        lb_search = new JLabel("Tìm kiếm:");
        
        lb_cust_name = new JLabel("Tên khách hàng");
        lb_cust_phone = new JLabel("Số điện thoại");
        lb_cust_address = new JLabel("Địa chỉ");
        lb_cust_birthday = new JLabel("Ngày sinh");
                
        tf_cust_name = new JTextField();
        tf_cust_phone = new JTextField();
        tf_cust_address = new JTextField();
        tf_cust_birthday = new JTextField();
        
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
        
        sp_table_customers = new JScrollPane();
        sp_table_customers.setViewportView(tb_customers);
        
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
                    .addComponent(lb_cust_name)
                    .addComponent(tf_cust_name)
                )
                .addGroup(gl_search.createSequentialGroup()
                    .addGroup(gl_search.createSequentialGroup()
                        .addComponent(lb_cust_phone)
                        .addComponent(tf_cust_phone)
                    )
                    .addGroup(gl_search.createSequentialGroup()
                        .addComponent(lb_cust_address)
                        .addComponent(tf_cust_address)
                    )
                    .addGroup(gl_search.createSequentialGroup()
                        .addComponent(lb_cust_birthday)
                        .addComponent(tf_cust_birthday)
                    )
                )
            )
                    
            // Action buttons
            .addGroup(gl_search.createSequentialGroup()
                .addComponent(btn_history)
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
                    
            // Customer details
            .addGroup(gl_search.createSequentialGroup()
                .addGroup(gl_search.createParallelGroup()
                    .addComponent(lb_cust_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_cust_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )
                .addGroup(gl_search.createParallelGroup()
                    .addGroup(gl_search.createParallelGroup()
                        .addComponent(lb_cust_phone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_cust_phone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                    .addGroup(gl_search.createParallelGroup()
                        .addComponent(lb_cust_address, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_cust_address, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                    .addGroup(gl_search.createParallelGroup()
                        .addComponent(lb_cust_birthday, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_cust_birthday, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                )
            )
                
            // Action buttons
            .addGroup(gl_search.createParallelGroup()
                .addComponent(btn_history)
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
            .addComponent(sp_table_customers)
        );
        gl_main.setVerticalGroup(
            gl_main.createSequentialGroup()
            .addComponent(lb_title)
            .addComponent(pn_search)
            .addComponent(sp_table_customers)
        );
    }
    // </editor-fold>
    
    // <editor-fold defaultstate="collapsed" desc="Variable declaration">
    private JPanel pn_search;
    private JLabel lb_title;
    private JLabel lb_search;
    private JLabel lb_cust_name;
    private JLabel lb_cust_phone;
    private JLabel lb_cust_address;
    private JLabel lb_cust_birthday;
    private JTextField tf_cust_name;
    private JTextField tf_cust_phone;
    private JTextField tf_cust_address;
    private JTextField tf_cust_birthday;
    private JButton btn_history;
    private JButton btn_add;
    private JButton btn_edit;
    private JButton btn_save;
    private JButton btn_cancel;
    private JButton btn_delete;    
    private JTable tb_customers;
    private JScrollPane sp_table_customers;
    // </editor-fold>
}
