package StorePages;

import Addon.ReadOnlyTableModel;
import Addon.TableUtils;
import Entities.Voucher;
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
    private static int tb_vouchers_selected_row = 0;
    
    public Settings(Data data) {
        this.data = data;
        init_components();
        
        lb_warning.setVisible(false);
        view_store_settings();
        view_table();        
    }
    
    private void view_store_settings() {
        tf_store_name.setText(data.config.get_store_name());
        tf_phone.setText(data.config.get_phone());
        tf_address.setText(data.config.get_address());
        tf_warning_slowmoving.setText("" + data.config.get_warning_slowmoving());
        tf_warning_nearexpiry.setText("" + data.config.get_warning_nearexpiry());
        tf_receiver_bank.setText(data.config.get_receiver_bank());
        tf_receiver_bank_number.setText(data.config.get_receiver_bank_number());
        tf_receiver_name.setText(data.config.get_receiver_name());
    }
    
    private void view_table() {      
        DefaultTableModel model = (DefaultTableModel) this.tb_vouchers.getModel();
        model.setNumRows(0);
        for (Voucher v : data.voucher_list) {
            model.addRow(new Object[] {
                v.get_name(),
                v.get_discount_string()
            });
        }
        TableUtils.adjust_table_height(tb_vouchers);
        try {
            tb_vouchers.setRowSelectionInterval(tb_vouchers_selected_row, tb_vouchers_selected_row);
        } catch (IllegalArgumentException e) { }
    }
    
     private void tb_vouchers_mouse_clicked(MouseEvent event) {
        tb_vouchers_selected_row = this.tb_vouchers.getSelectedRow();
    }
    
    private void tb_vouchers_key_released(KeyEvent event) {
        tb_vouchers_selected_row = this.tb_vouchers.getSelectedRow();
    }
    
    private void btn_add_clicked(ActionEvent event) {
        String name = this.tf_voucher_name.getText();
        String discount_string = this.tf_voucher_discount.getText();
        
        if (name.isEmpty() || discount_string.isEmpty()) return;
        
        Voucher.VoucherType type = null;
        if (cb_voucher_type.getSelectedIndex() == 0) {
            type = Voucher.VoucherType.AMOUNT;
        } else if (cb_voucher_type.getSelectedIndex() == 1) {
            type = Voucher.VoucherType.PERCENT;
        }
        
        Voucher new_voucher = new Voucher();
        data.voucher_list.add(new_voucher);
        tb_vouchers_selected_row = data.voucher_list.size() - 1;
        
        Voucher v = data.voucher_list.get(tb_vouchers_selected_row);
        
        v.set_name(name);
        v.set_discount(discount_string, type);
        
        view_table();
        
        this.tf_voucher_name.setText("");
        this.tf_voucher_discount.setText("");
    }
    
    private void btn_save_clicked(ActionEvent event) {
        Configuration c = data.config;
        
        c.set_store_name(tf_store_name.getText());
        c.set_phone(tf_phone.getText());
        c.set_address(tf_address.getText());
        c.set_receiver_bank(tf_receiver_bank.getText());
        c.set_receiver_bank_number(tf_receiver_bank_number.getText());
        c.set_receiver_name(tf_receiver_name.getText());
        
        String warning_slowmoving = tf_warning_slowmoving.getText();
        if (warning_slowmoving == null || warning_slowmoving.isEmpty()) {
            c.set_warning_slowmoving(30);
        } else {
            c.set_warning_slowmoving(Integer.parseInt(warning_slowmoving));
        }
        
        String warning_nearexpiry = tf_warning_nearexpiry.getText();
        if (warning_nearexpiry == null || warning_nearexpiry.isEmpty()) {
            c.set_warning_nearexpiry(30);
        } else {
            c.set_warning_nearexpiry(Integer.parseInt(warning_nearexpiry));
        }
        
        lb_warning.setText("Lưu cài đặt thành công!");
        lb_warning.setVisible(true);
    }
    
    public void set_callback_on_btn_save_clicked(Runnable callback) {
        btn_save.addActionListener(e -> callback.run());
    }
    
    private void btn_delete_clicked(ActionEvent event) {
        if (data.voucher_list.size() <= 0) return;
        
        String temp_name = data.voucher_list.get(tb_vouchers_selected_row).get_name();
        
        int option = JOptionPane.showConfirmDialog(
            this,
            "Bạn có muốn xoá mã giảm giá '" + temp_name + "' không?",
            "Xoá mã giảm giá",
            JOptionPane.YES_NO_OPTION
        );
        
        if (option == JOptionPane.YES_NO_OPTION) {
            data.voucher_list.remove(tb_vouchers_selected_row);
            if (tb_vouchers_selected_row > data.employee_list.size() - 1) tb_vouchers_selected_row--;
            if (tb_vouchers_selected_row < 0) tb_vouchers_selected_row = 0;
            
            view_table();
        }
    }
    
    public void reset() {
        lb_warning.setVisible(false);
        view_store_settings();
        view_table();
        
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
        cb_size = new JComboBox(new String[] {"K80 (80mm)", "K57 (57mm)"});
        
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
        
        lb_warning = new JLabel();
        lb_warning.setVisible(false);
        
        pn_voucher = new JPanel();
        pn_voucher.setBackground(Color.LIGHT_GRAY);
        
        lb_voucher = new JLabel("Mã giảm giá");
        lb_voucher.setFont(Theme.FNT_SUBTITLE);
        
        lb_voucher_name = new JLabel("Mã mới");
        tf_voucher_name = new JTextField();
        
        lb_voucher_type = new JLabel("Loại");
        cb_voucher_type = new JComboBox(new String[] {"đ", "%"});
        
        lb_voucher_discount = new JLabel("Giá trị");
        tf_voucher_discount = new JTextField();
                
        tb_vouchers = new JTable(new ReadOnlyTableModel(new String[] {"Mã", "Giảm"}, 0));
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
        tb_vouchers.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        
        TableUtils.set_cell_padding(tb_vouchers, Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT);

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
                .addGroup(gl_information.createSequentialGroup()
                    .addComponent(btn_save)
                    .addComponent(lb_warning)
                )
        );
        gl_information.setVerticalGroup(
            gl_information.createSequentialGroup()
                .addComponent(lb_information)
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_store_name)
                        .addComponent(tf_store_name, 30, 30, 30)
                    )
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_phone)
                        .addComponent(tf_phone, 30, 30, 30)
                    )
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_address)
                        .addComponent(tf_address, 30, 30, 30)
                    )
                )
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_warning_slowmoving)
                        .addComponent(tf_warning_slowmoving, 30, 30, 30)
                    )
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_warning_nearexpiry)
                        .addComponent(tf_warning_nearexpiry, 30, 30, 30)
                    )
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_size)
                        .addComponent(cb_size, 30, 30, 30)
                    )
                )
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_receiver_bank)
                        .addComponent(tf_receiver_bank, 30, 30, 30)
                    )
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_receiver_bank_number)
                        .addComponent(tf_receiver_bank_number, 30, 30, 30)
                    )
                    .addGroup(gl_information.createSequentialGroup()
                        .addComponent(lb_receiver_name)
                        .addComponent(tf_receiver_name, 30, 30, 30)
                    )
                )
                .addGroup(gl_information.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(btn_save)
                    .addComponent(lb_warning)
                )
        );
        
        // Voucher layout setup
        
        GroupLayout gl_voucher = new GroupLayout(pn_voucher);
        pn_voucher.setLayout(gl_voucher);
        gl_voucher.setAutoCreateGaps(true);
        gl_voucher.setAutoCreateContainerGaps(true);

        gl_voucher.setHorizontalGroup(
            gl_voucher.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_voucher)
                .addComponent(tb_vouchers)
                .addGroup(gl_voucher.createSequentialGroup()
                    .addGroup(gl_voucher.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(lb_voucher_name)
                        .addComponent(tf_voucher_name)
                    )
                    .addGroup(gl_voucher.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(lb_voucher_type)
                        .addComponent(cb_voucher_type)
                    )
                    .addGroup(gl_voucher.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(lb_voucher_discount)
                        .addComponent(tf_voucher_discount)
                    )
                )
                .addGroup(gl_voucher.createSequentialGroup()
                    .addComponent(btn_add)
                    .addComponent(btn_delete)
                )
        );

        gl_voucher.setVerticalGroup(
            gl_voucher.createSequentialGroup()
                .addComponent(lb_voucher)
                .addComponent(tb_vouchers, 30, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE)
                .addGroup(gl_voucher.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(gl_voucher.createSequentialGroup()
                        .addComponent(lb_voucher_name)
                        .addComponent(tf_voucher_name, 30, 30, 30)
                    )
                    .addGroup(gl_voucher.createSequentialGroup()
                        .addComponent(lb_voucher_type)
                        .addComponent(cb_voucher_type, 30, 30, 30)
                    )
                    .addGroup(gl_voucher.createSequentialGroup()
                        .addComponent(lb_voucher_discount)
                        .addComponent(tf_voucher_discount, 30, 30, 30)
                    )
                )
                .addGroup(gl_voucher.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(btn_add)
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
    private JLabel lb_voucher_name;
    private JLabel lb_voucher_type;
    private JLabel lb_voucher_discount;
    private JLabel lb_warning;
    
    private JTextField tf_store_name;
    private JTextField tf_phone;
    private JTextField tf_address;
    private JTextField tf_warning_slowmoving;
    private JTextField tf_warning_nearexpiry;
    private JTextField tf_receiver_bank;
    private JTextField tf_receiver_bank_number;
    private JTextField tf_receiver_name;
    private JTextField tf_voucher_name;
    private JTextField tf_voucher_discount;
    
    private JTable tb_vouchers;
    
    private JComboBox cb_size;
    private JComboBox cb_voucher_type;
    
    private JButton btn_add;
    private JButton btn_save;
    private JButton btn_delete;
}