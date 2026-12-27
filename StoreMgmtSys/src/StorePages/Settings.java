package StorePages;

import Addon.ReadOnlyTableModel;
import Addon.TableUtils;
import StoreMgmtSys.Configuration;
import StoreMgmtSys.Data;
import ThemedContainer.Theme;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Settings extends JPanel {
    protected Data data = null;
    private static int tb_set_selected_row = 0;
    
    public Settings(Data data) {
        this.data = data;
        init_components();
        
        
        //view_table();
    }
    
    private void view_selected_row_data() {
        try {
            Configuration e = data.config_list.get(tb_set_selected_row);
            
            this.tf_voucher_name.setText(e.get_voucher_name());
        } catch (IndexOutOfBoundsException e) {
            this.tf_voucher_name.setText("");
        }
        
        activate_edit_buttons(false);
    }
    
    private void view_table() {      
        DefaultTableModel model = (DefaultTableModel) this.tb_vouchers.getModel();
        model.setNumRows(0);
        int n = 1;
        for (Configuration c : data.config_list) {
            model.addRow(new Object[] {
                n++,
                c.get_voucher_name(),
                c.get_voucher_discount()
            });
        }
        TableUtils.adjust_table_height(tb_vouchers);
        try {
            tb_vouchers.setRowSelectionInterval(tb_set_selected_row, tb_set_selected_row);
        } catch (IllegalArgumentException e) { }
        
        
    }
    
    private void activate_edit_buttons(boolean checked) {
        activate_text_field(checked);
        
        this.btn_save.setEnabled(checked);
        this.btn_cancel.setEnabled(checked);
        this.btn_add.setEnabled(!checked);
        this.btn_edit.setEnabled(!checked);
    }
    
    private void activate_text_field(boolean checked) {
        this.tf_voucher_name.setEditable(checked);
    }
    
    private void set_selected_voucher_data(Configuration c) {
        c.set_voucher_name(this.tf_voucher_name.getText());
    }
    
     private void tb_vouchers_mouse_clicked(MouseEvent event) {
        tb_set_selected_row = this.tb_vouchers.getSelectedRow();
        view_selected_row_data();
    }
    
    private void tb_vouchers_key_released(KeyEvent event) {
        tb_set_selected_row = this.tb_vouchers.getSelectedRow();
        view_selected_row_data();
    }
    
    private void btn_add_clicked(ActionEvent event) {
        Configuration new_voucher = new Configuration();
        data.config_list.add(new_voucher);
        tb_set_selected_row = data.config_list.size() - 1;
        view_table();
        
        this.tf_voucher_name.setText("");
        this.tf_voucher_discount.setText("");
        
        activate_edit_buttons(true);
    }
    
   
    
    private void btn_save_clicked(ActionEvent event) {
        Configuration c = data.config_list.get(tb_set_selected_row);
        set_selected_voucher_data(c);
        
        view_selected_row_data();
        view_table();
        
        activate_text_field(false);
    }
    
    private void btn_delete_clicked(ActionEvent event) {
        String temp_name = this.tf_voucher_name.getText();
        
        int option = JOptionPane.showConfirmDialog(
            this,
            "Bạn có muốn xoá mã giảm giá '" + temp_name + "' không?",
            "Xoá mã giảm giá",
            JOptionPane.YES_NO_OPTION
        );
        
        if (option == JOptionPane.YES_NO_OPTION) {
            data.config_list.remove(tb_set_selected_row);
            if (tb_set_selected_row > data.employee_list.size() - 1) tb_set_selected_row--;
            if (tb_set_selected_row < 0) tb_set_selected_row = 0;
            
            view_selected_row_data();
            view_table();
        }
    }
    
    public void reset() {
        
    }
    

    
    private void init_components() {
        // Object initialization
        
        pn_information = new JPanel();
        pn_information.setBackground(Color.LIGHT_GRAY);
        
        lb_title = new JLabel("Cài đặt & dữ liệu");
        lb_title.setFont(Theme.FNT_TITLE);
        
        lb_information = new JLabel("Thông tin cửa hàng và hóa đơn"); 
        lb_information.setFont(Theme.FNT_SUBTITLE);
        lb_store_name = new JLabel("Tên cửa hàng");
      
        tf_store_name = new JTextField();
        
        lb_phone = new JLabel("Điện thoại");
        tf_phone = new JTextField();
        
        lb_address = new JLabel("Địa chỉ");
        tf_address = new JTextField();
        
        lb_size = new JLabel("Khổ giấy in hóa đơn mặc định");
        cb_size = new JComboBox(
            new String[] {
                "K80 (80mm)",
                "K57 (57mm)"
            }
        );
        
        lb_warning_slowmoving = new JLabel("Cảnh báo hàng chậm bán sau (ngày)");
        tf_warning_slowmoving = new JTextField();
        
        lb_warning_nearexpiry = new JLabel("Cảnh báo sắp hết hạn trước (ngày)");
        tf_warning_nearexpiry = new JTextField();
        
        lb_receiver_bank = new JLabel("Ngân hàng nhận chuyển khoản");
        tf_receiver_bank = new JTextField();
        
        lb_receiver_bank_number = new JLabel("Số tài khoản");
        tf_receiver_bank_number = new JTextField();
        
        lb_receiver_name = new JLabel("Chủ tài khoản");
        tf_receiver_name = new JTextField();
        
        pn_voucher = new JPanel();
        pn_voucher.setBackground(Color.LIGHT_GRAY);
        
        lb_voucher = new JLabel("Mã giảm giá");
        lb_voucher.setFont(Theme.FNT_SUBTITLE);
        
        lb_voucher_new = new JLabel("Mã mới");
        tf_voucher_new = new JTextField();
        
        lb_voucher_type = new JLabel("Loại");
        tf_voucher_type = new JTextField();
        cb_voucher_type = new JComboBox(
            new String[] {
                "đ",
                "%"
            }
        );
        
        lb_voucher_value = new JLabel("Giá trị");
        tf_voucher_value = new JTextField();
        
        
        tb_vouchers = new JTable(
            new ReadOnlyTableModel(
                new String[] {
                    "Mã",
                    "Giảm"
                },
                0
            )
        );
        tb_vouchers.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                tb_vouchers_mouse_clicked(event);
            }
        });
        tb_vouchers.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent event) {
                tb_vouchers_key_released(event);
            }
        });

        
        btn_save = new JButton("Lưu cài đặt");
        btn_save.addActionListener(this::btn_save_clicked);
        
        btn_add = new JButton("Thêm");
        btn_add.addActionListener(this::btn_add_clicked);
        
        btn_delete = new JButton("Xóa");
        btn_delete.addActionListener(this::btn_delete_clicked);
        
        // Information layout setup
        GroupLayout gl_information = new GroupLayout(pn_information);
        pn_information.setLayout(gl_information);
        gl_information.setAutoCreateGaps(true);
        gl_information.setAutoCreateContainerGaps(true);

        gl_information.setHorizontalGroup(
            gl_information.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_information)
                .addGroup(gl_information.createSequentialGroup()
                    .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(lb_store_name)
                        .addComponent(tf_store_name)
                        .addComponent(lb_warning_slowmoving)
                        .addComponent(tf_warning_slowmoving)
                        .addComponent(lb_receiver_bank)
                        .addComponent(tf_receiver_bank)
                    )
                    .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(lb_phone)
                        .addComponent(tf_phone)
                        .addComponent(lb_warning_nearexpiry)
                        .addComponent(tf_warning_nearexpiry)
                        .addComponent(lb_receiver_bank_number)
                        .addComponent(tf_receiver_bank_number)
                    )
                    .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(lb_address)
                        .addComponent(tf_address)
                        .addComponent(lb_size)
                        .addComponent(cb_size)
                        .addComponent(lb_receiver_name)
                        .addComponent(tf_receiver_name)
                    )
                )
                .addComponent(btn_save)
        );

        gl_information.setVerticalGroup(
            gl_information.createSequentialGroup()
                .addComponent(lb_information)
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_store_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_store_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_phone)
                        .addComponent(tf_phone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_address, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_address, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                )
                .addGroup(gl_information.createParallelGroup(
                    GroupLayout.Alignment.LEADING
                )
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_warning_slowmoving, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_warning_slowmoving, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_warning_nearexpiry, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_warning_nearexpiry, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_size, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(cb_size, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                )
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_receiver_bank, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_receiver_bank, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_receiver_bank_number, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_receiver_bank_number, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_receiver_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_receiver_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                )
                .addComponent(btn_save)
        );
        
        // Voucher layout setup
        GroupLayout gl_voucher = new GroupLayout(pn_voucher);
        pn_voucher.setLayout(gl_voucher);

        gl_voucher.setAutoCreateGaps(true);
        gl_voucher.setAutoCreateContainerGaps(true);

        gl_voucher.setHorizontalGroup(
            gl_voucher.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_voucher)
                .addGroup(gl_voucher.createSequentialGroup()
                    .addGroup(gl_voucher.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(lb_voucher_new)
                        .addComponent(tf_voucher_new)
                    )
                    .addGroup(gl_voucher.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(lb_voucher_type)
                        .addComponent(cb_voucher_type)
                    )
                    .addGroup(gl_voucher.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(lb_voucher_value)
                        .addComponent(tf_voucher_value)
                    )
                )
                .addGroup(gl_voucher.createSequentialGroup()
                    .addComponent(btn_add)
                    .addComponent(btn_delete)
                )
                .addComponent(tb_vouchers)
        );

        gl_voucher.setVerticalGroup(
            gl_voucher.createSequentialGroup()
                .addComponent(lb_voucher)
                .addGroup(gl_voucher.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(gl_voucher.createSequentialGroup()
                        .addComponent(lb_voucher_new, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_voucher_new, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                    .addGroup(gl_voucher.createSequentialGroup()
                        .addComponent(lb_voucher_type, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(cb_voucher_type, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                    .addGroup(gl_voucher.createSequentialGroup()
                        .addComponent(lb_voucher_value, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_voucher_value, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                )
                .addGroup(gl_voucher.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(btn_add)
                    .addComponent(btn_delete)
                )
                .addComponent(tb_vouchers)
        );
        
        
        
        // Main layout setup
        GroupLayout gl_main = new GroupLayout(this);
        setLayout(gl_main);
        gl_main.setAutoCreateGaps(true);
        gl_main.setAutoCreateContainerGaps(true);
        
        gl_main.setHorizontalGroup(
            gl_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_title)
            .addComponent(pn_information)
            .addComponent(pn_voucher)
        );
        gl_main.setVerticalGroup(
            gl_main.createSequentialGroup()
            .addComponent(lb_title)
            .addComponent(pn_information)
            .addComponent(pn_voucher)
        );
    }
        
    
    
   
    
    private JPanel pn_information;
    private JPanel pn_voucher;
    
    private JLabel lb_title;
    private JLabel lb_information;
    private JLabel lb_store_name;
    private JLabel lb_phone;
    private JLabel lb_address;
    private JLabel lb_size;
    private JLabel lb_warning_slowmoving;
    private JLabel lb_warning_nearexpiry;
    private JLabel lb_receiver_bank;
    private JLabel lb_receiver_bank_number;
    private JLabel lb_receiver_name;
    private JLabel lb_voucher;
    private JLabel lb_voucher_new;
    private JLabel lb_voucher_type;
    private JLabel lb_voucher_value;
    
    private JTextField tf_store_name;
    private JTextField tf_phone;
    private JTextField tf_address;
    private JTextField tf_size;
    private JTextField tf_warning_slowmoving;
    private JTextField tf_warning_nearexpiry;
    private JTextField tf_receiver_bank;
    private JTextField tf_receiver_bank_number;
    private JTextField tf_receiver_name;
    private JTextField tf_voucher_name;
    private JTextField tf_voucher_discount;
    private JTextField tf_voucher_new;
    private JTextField tf_voucher_type;
    private JTextField tf_voucher_value;
    
    
    private JTable tb_vouchers;
    
    private JComboBox cb_size;
    private JComboBox cb_voucher_type;
    
    
   
    
    private JButton btn_add;
    private JButton btn_edit;
    private JButton btn_save;
    private JButton btn_cancel;
    private JButton btn_delete;    
    
    // Particular customer page


   

}