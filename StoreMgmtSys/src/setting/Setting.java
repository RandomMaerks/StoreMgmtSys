/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package setting;

import javaapplication25.Settingss;

import Accounts.Employee;
import Addon.ReadOnlyTableModel;
import Addon.TableUtils;
import StoreMgmtSys.Data;
import ThemedContainer.Theme;
import java.awt.Color;
import java.awt.event.*;
import javaapplication25.Settingss;
import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Admin
 */
public class Setting extends JPanel{
    protected Data data = null;
    private static int tb_set_selected_row = 0;
    
    
    public Setting(Data data) {
        this.data = data;
        init_components();
        
        activate_text_field(false);
        
        view_selected_row_data();
       /* view_table(); */
    }
    
    private void view_selected_row_data() {
        try {
            Settingss s = data.setting_list.get(tb_set_selected_row);

            this.tf_set_store_name.setText(s.get_store_name());
            this.tf_set_address.setText(s.get_address());
            this.tf_set_warning_slowmoving.setText(s.get_warning_slowmoving());
            this.tf_set_warning_nearexpiry.setText(s.get_warning_nearexpiry());
            this.tf_set_receiver_bank.setText(s.get_receiver_bank());
            this.tf_set_receiver_bank_number.setText(s.get_receiver_bank_number());
            this.tf_set_receiver_name.setText(s.get_receiver_name());
            
        } catch (IndexOutOfBoundsException e) {
            this.tf_set_store_name.setText("");
            this.tf_set_address.setText("");
            this.tf_set_warning_slowmoving.setText("");
            this.tf_set_warning_nearexpiry.setText("");
            this.tf_set_receiver_bank.setText("");
            this.tf_set_receiver_bank_number.setText("");
            this.tf_set_receiver_name.setText("");
        }
        
        activate_edit_buttons(false);
    }
    
    private void activate_edit_buttons(boolean checked) {
        activate_text_field(checked);
        this.btn_save.setEnabled(checked);
    }
    
    private void activate_text_field(boolean checked) {
        this.tf_set_store_name.setEditable(checked);
        this.tf_set_address.setEditable(checked);
        this.tf_set_warning_slowmoving.setEditable(checked);
        this.tf_set_warning_nearexpiry.setEditable(checked);
        this.tf_set_receiver_bank.setEditable(checked);
        this.tf_set_receiver_bank_number.setEditable(checked);
        this.tf_set_receiver_name.setEditable(checked);    
    }
    
    private void set_selected_setting_data(Settingss s) {
        s.set_store_name(this.tf_set_store_name.getText());
        s.set_address(this.tf_set_address.getText());
        s.set_warning_slowmoving(Integer.valueOf(this.tf_set_warning_slowmoving.getText()));
        s.set_warning_nearexpiry(Integer.valueOf(this.tf_set_warning_nearexpiry.getText()));
        s.set_receiver_bank(this.tf_set_receiver_bank.getText());
        s.set_receiver_bank_number(this.tf_set_receiver_bank_number.getText());
        s.set_receiver_name(this.tf_set_receiver_name.getText());

        
    }
    
    /*private void tb_employees_mouse_clicked(MouseEvent event) {
        tb_emp_selected_row = this.tb_employees.getSelectedRow();
        view_selected_row_data();
    }
    
    private void tb_employees_key_released(KeyEvent event) {
        tb_emp_selected_row = this.tb_employees.getSelectedRow();
        view_selected_row_data();
    }
    
    private void btn_add_clicked(ActionEvent event) {
        Employee new_employee = new Employee();
        data.employee_list.add(new_employee);
        tb_emp_selected_row = data.employee_list.size() - 1;
        view_table();
        
        this.tf_emp_name.setText("");
        
        activate_edit_buttons(true);
    }
    
    private void btn_edit_clicked(ActionEvent event) {
        activate_edit_buttons(true);
    } */
    
    private void btn_save_clicked(ActionEvent event) {
        Setting s = data.setting_list.get(tb_set_selected_row);
        set_selected_setting_data(s);
        
        view_selected_row_data();
        /*view_table(); */
        
        activate_text_field(false);
    }
    
    private void btn_delete_clicked(ActionEvent event) {
        String voucher = this.tf_set_voucher.getText();
        
        int option = JOptionPane.showConfirmDialog(
            this,
            "Bạn có muốn xoá mã giảm giá '" + voucher + "' không?",
            "Xoá mã giảm giá",
            JOptionPane.YES_NO_OPTION
        );
    }
    

    
    private void init_components() {
        // Object initialization
        
        pn_information = new JPanel();
        pn_information.setBackground(Color.LIGHT_GRAY);
        
        
        lb_set_information = new JLabel("Thông tin cửa hàng và hóa đơn");           
        lb_set_store_name = new JLabel("Tên cửa hàng");
        lb_set_store_name.setFont(Theme.FNT_TITLE);
        tf_set_store_name = new JTextField();
        
        lb_set_phone = new JLabel("Điện thoại");
        tf_set_phone = new JTextField();
        
        lb_set_address = new JLabel("Địa chỉ");
        tf_set_address = new JTextField();
        
        lb_set_size = new JLabel("Khổ giấy in hóa đơn mặc định");
        cb_set_size = new JComboBox(
            new String[] {
                "K80 (80mm)",
                "K57 (57mm)"
            }
        );
        
        lb_set_warning_slowmoving = new JLabel("Cảnh báo hàng chậm bán sau (ngày");
        tf_set_warning_slowmoving = new JTextField();
        
        lb_set_warning_nearexpiry = new JLabel("Cảnh báo sắp hết hạn trước (ngày");
        tf_set_warning_nearexpiry = new JTextField();
        
        lb_set_receiver_bank = new JLabel("Ngân hàng nhận chuyển khoản");
        tf_set_receiver_bank = new JTextField();
        
        lb_set_receiver_bank_number = new JLabel("Số tài khoản");
        tf_set_receiver_bank_number = new JTextField();
        
        lb_set_receiver_name = new JLabel("Chủ tài khoản");
        tf_set_receiver_name = new JTextField();
        
        lb_set_voucher = new JLabel("Mã giảm giá");
        tb_set_voucher = new JTable(
            new ReadOnlyTableModel(
                new String[] {
                    "Mã",
                    "Giảm"
                },
                0
            )
        );

        
        btn_save = new JButton("Lưu cài đặt");
        btn_save.addActionListener(this::btn_save_clicked);
        
        
        
        GroupLayout gl_information = new GroupLayout(pn_information);
        pn_information.setLayout(gl_information);
        gl_information.setAutoCreateGaps(true);
        gl_information.setAutoCreateContainerGaps(true);
        
        gl_information.setHorizontalGroup(
            gl_information.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_set_information)
            
            .addGroup(gl_information.createSequentialGroup()
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_set_store_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_set_store_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_set_phone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_set_phone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )   
            
            )
            .addGroup(gl_information.createSequentialGroup()
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_set_address, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_set_address, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_set_phone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_set_phone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )   
            
            )
            .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_set_size, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(cb_set_size, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(gl_information.createSequentialGroup()
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_set_warning_slowmoving, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_set_warning_slowmoving, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_set_warning_nearexpiry, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_set_warning_nearexpiry, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )   
            
            )
            .addGroup(gl_information.createSequentialGroup()
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_set_receiver_bank, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_set_receiver_bank, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_set_receiver_bank_number, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_set_receiver_bank_number, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )   
            
            )
            .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_set_receiver_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_set_receiver_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
            )
            
                
            
        );
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
}


    
    
   
    
    private JPanel pn_information;
    private JLabel lb_set_information;
    private JLabel lb_set_store_name;
    private JLabel lb_set_phone;
    private JLabel lb_set_address;
    private JLabel lb_set_size;
    private JLabel lb_set_warning_slowmoving;
    private JLabel lb_set_warning_nearexpiry;
    private JLabel lb_set_receiver_bank;
    private JLabel lb_set_receiver_bank_number;
    private JLabel lb_set_receiver_name;
    private JLabel lb_set_voucher;
    
    private JTextField tf_set_store_name;
    private JTextField tf_set_phone;
    private JTextField tf_set_address;
    private JTextField tf_set_size;
    private JTextField tf_set_warning_slowmoving;
    private JTextField tf_set_warning_nearexpiry;
    private JTextField tf_set_receiver_bank;
    private JTextField tf_set_receiver_bank_number;
    private JTextField tf_set_receiver_name;
    private JTextField tf_set_voucher;
    
    private JTable tb_set_voucher;
    
    private JComboBox cb_set_size;
    
    
   
    
    private JButton btn_add;
    private JButton btn_edit;
    private JButton btn_save;
    private JButton btn_cancel;
    private JButton btn_delete;    
    
    // Particular customer page


   

}