package StorePages;

import Accounts.Vendor;
import Addon.MultiLineTableCellRenderer;
import Addon.ReadOnlyTableModel;
import Addon.TableUtils;
import Entities.Import;
import StoreMgmtSys.Data;
import ThemedContainer.CardPanel;
import ThemedContainer.ColoredButton;
import ThemedContainer.Theme;


import java.awt.CardLayout;
import java.awt.Color;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.table.*;

public class VendorMgmt extends JPanel {
    protected Data data = null;
    private static int tb_vend_selected_row = 0;
    
    public VendorMgmt(Data data) {
        this.data = data;
        init_components();
    
        activate_text_field(false);
        
        view_selected_row_data();
        view_table();
    }
    
    private void view_selected_row_data() {
        try {
            Vendor v = data.vendor_list.get(tb_vend_selected_row);

            this.tf_vend_name.setText(v.get_name());
            this.tf_vend_contact.setText(v.get_contact_name());
            this.tf_vend_phone.setText(v.get_phone());
            this.tf_vend_address.setText(v.get_address());
        } catch (IndexOutOfBoundsException e) {
            this.tf_vend_name.setText("");
            this.tf_vend_contact.setText("");
            this.tf_vend_phone.setText("");
            this.tf_vend_address.setText("");
        }
        
        activate_edit_buttons(false);
    }
    
    private void view_table() {      
        DefaultTableModel model = (DefaultTableModel) this.tb_vendors.getModel();
        model.setNumRows(0);
        int total_debt = 0;
        for (Vendor v : data.vendor_list) {
            model.addRow(new Object[] {
                v.get_name(),
                v.get_contact_name(),
                v.get_phone(),
                v.get_address(),
                Theme.parse_currency(v.get_total_import()),
                Theme.parse_currency(v.get_total_debt())
            });
            total_debt += v.get_total_debt();
        }
        TableUtils.adjust_table_height(tb_vendors);
        try {
            tb_vendors.setRowSelectionInterval(tb_vend_selected_row, tb_vend_selected_row);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        
        lb_description.setText("Tổng công nợ phải trả: " + Theme.parse_currency(total_debt));
    }
    
    private void activate_edit_buttons(boolean checked) {
        activate_text_field(checked);
        
        this.btn_save.setEnabled(checked);
        this.btn_cancel.setEnabled(checked);
        
        this.btn_add.setEnabled(!checked);
        this.btn_edit.setEnabled(!checked);
    }
    
    private void activate_text_field(boolean checked) {
        this.tf_vend_name.setEditable(checked);
        this.tf_vend_contact.setEditable(checked);
        this.tf_vend_phone.setEditable(checked);
        this.tf_vend_address.setEditable(checked);
    }
    
    private void set_selected_vendor_data(Vendor v) {
        v.set_name(this.tf_vend_name.getText());
        v.set_contact_name(this.tf_vend_contact.getText());
        v.set_phone(this.tf_vend_phone.getText());
        v.set_address(this.tf_vend_address.getText());
    }
    
    private void tb_vendors_mouse_clicked(MouseEvent event) {
        tb_vend_selected_row = this.tb_vendors.getSelectedRow();
        view_selected_row_data();
    }
    
    private void tb_vendors_key_released(KeyEvent event) {
        tb_vend_selected_row = this.tb_vendors.getSelectedRow();
        view_selected_row_data();
    }
   
    private void btn_add_clicked(ActionEvent event) {
        Vendor new_vendor = new Vendor();
        data.vendor_list.add(new_vendor);
        tb_vend_selected_row = data.vendor_list.size() - 1;
        view_table();
        
        this.tf_vend_name.setText("");
        this.tf_vend_contact.setText("");
        this.tf_vend_phone.setText("");
        this.tf_vend_address.setText("");
        
        activate_edit_buttons(true);
    }
    
    private void btn_edit_clicked(ActionEvent event) {
        activate_edit_buttons(true);
    }
    
    private void btn_save_clicked(ActionEvent event) {
        Vendor v = data.vendor_list.get(tb_vend_selected_row);
        set_selected_vendor_data(v);
        
        view_selected_row_data();
        view_table();
        
        activate_text_field(false);
    }
    
    private void btn_cancel_clicked(ActionEvent event) {
        view_selected_row_data();
    }
    
    private void btn_delete_clicked(ActionEvent event) {
        String tvend_name = this.tf_vend_name.getText();
        
        int option = JOptionPane.showConfirmDialog(
            this,
            "Bạn có muốn xoá nhà cung cấp '" + tvend_name + "' không?",
            "Xoá nhà cung cấp",
            JOptionPane.YES_NO_OPTION
        );
        
        if (option == JOptionPane.YES_NO_OPTION) {
            data.vendor_list.remove(tb_vend_selected_row);
            if (tb_vend_selected_row > data.vendor_list.size() - 1) tb_vend_selected_row--;
            if (tb_vend_selected_row < 0) tb_vend_selected_row = 0;
            
            view_selected_row_data();
            view_table();
        }
    }
    
    private void btn_history_clicked(ActionEvent event) {
        Vendor v;
        
        try {
            v = data.vendor_list.get(tb_vend_selected_row);
        } catch (IndexOutOfBoundsException e) {
            return;
        }
        
        lb_partvend_name.setText(v.get_name());
        
        pn_partvend_contact.set_data(v.get_contact_name());
        pn_partvend_phone.set_data(v.get_phone());
        pn_partvend_address.set_data(v.get_address());
        pn_partvend_debt.set_data(Theme.parse_currency(v.get_total_debt()));
        
        DefaultTableModel model = (DefaultTableModel) this.tb_partvend_imports.getModel();
        model.setNumRows(0);
        for (Import i : v.imports) {
            model.addRow(new Object[] {
                i.get_id(),
                i.get_date_string(),
                Theme.parse_currency(i.get_amount_total()),
                Theme.parse_currency(i.get_amount_paid()),
                Theme.parse_currency(i.get_amount_debt())
            });
        }
        TableUtils.adjust_table_height(tb_partvend_imports);
        
        cl_main.show(this, "PARTVEND");
    }
    
    private void btn_partvend_close_clicked(ActionEvent event) {
        cl_main.show(this, "OVERVIEW");
    }
    
    public void reset() {
        activate_text_field(false);
        view_selected_row_data();
        view_table();
    }
    
    // <editor-fold defaultstate="collapsed" desc="UI component initialization">  
    @SuppressWarnings("unchecked")
    private void init_components() {
        /* MAIN CUSTOMER OVERVIEW PAGE */
        
        // Object initialization    
        
        pn_search = new JPanel();
        pn_search.setBackground(Color.LIGHT_GRAY);
        
        lb_title = new JLabel("Nhà cung cấp");
        lb_title.setFont(Theme.FNT_TITLE);
        
        lb_description = new JLabel("Tổng công nợ phải trả: 0đ");
        lb_description.setForeground(Theme.CLR_SUBTITLE);
        
        lb_search = new JLabel("Tìm kiếm:");
        
        lb_vend_name = new JLabel("Tên nhà cung cấp");
        lb_vend_contact = new JLabel("Đầu mối");
        lb_vend_phone = new JLabel("Số điện thoại");
        lb_vend_address = new JLabel("Địa chỉ");
                
        tf_vend_name = new JTextField();
        tf_vend_contact = new JTextField();
        tf_vend_phone = new JTextField();
        tf_vend_address = new JTextField();
        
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
        
        tb_vendors = new JTable(
            new ReadOnlyTableModel(
                new String[] {
                    "Tên nhà cung cấp",
                    "Đầu mối",
                    "Điện thoại",
                    "Địa chỉ",
                    "Đã nhập",
                    "Công nợ"
                },
                0
            )
        );
        tb_vendors.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                tb_vendors_mouse_clicked(event);
            }
        });
        tb_vendors.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent event) {
                tb_vendors_key_released(event);
            }
        });
        tb_vendors.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        
        TableUtils.set_cell_padding(tb_vendors, Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT);
        
        DefaultTableColumnModel tbcm_customer = (DefaultTableColumnModel) tb_vendors.getColumnModel();
        tbcm_customer.getColumn(0).setPreferredWidth(200);
        tbcm_customer.getColumn(3).setPreferredWidth(300);
        
        sp_table_vendors = new JScrollPane();
        sp_table_vendors.setViewportView(tb_vendors);
        
        // Search layout setup
        
        GroupLayout gl_search = new GroupLayout(pn_search);
        pn_search.setLayout(gl_search);
        gl_search.setAutoCreateGaps(true);
        gl_search.setAutoCreateContainerGaps(true);
        
        gl_search.setHorizontalGroup(
            gl_search.createParallelGroup(GroupLayout.Alignment.LEADING)
            // "Tìm kiếm" text label
            .addComponent(lb_search)
                    
            // Vendor details
            .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(gl_search.createSequentialGroup()
                    .addComponent(lb_vend_name)
                    .addComponent(tf_vend_name)
                )
                .addGroup(gl_search.createSequentialGroup()
                    .addGroup(gl_search.createSequentialGroup()
                        .addComponent(lb_vend_contact)
                        .addComponent(tf_vend_contact)
                    )
                    .addGroup(gl_search.createSequentialGroup()
                        .addComponent(lb_vend_phone)
                        .addComponent(tf_vend_phone)
                    )
                    .addGroup(gl_search.createSequentialGroup()
                        .addComponent(lb_vend_address)
                        .addComponent(tf_vend_address)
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
                    
            // Vendor details
            .addGroup(gl_search.createSequentialGroup()
                .addGroup(gl_search.createParallelGroup()
                    .addComponent(lb_vend_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_vend_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                )
                .addGroup(gl_search.createParallelGroup()
                    .addGroup(gl_search.createParallelGroup()
                        .addComponent(lb_vend_contact, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_vend_contact, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                    .addGroup(gl_search.createParallelGroup()
                        .addComponent(lb_vend_phone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_vend_phone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    )
                    .addGroup(gl_search.createParallelGroup()
                        .addComponent(lb_vend_address, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tf_vend_address, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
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
        
        pn_overview = new JPanel();
                        
        // Main layout setup
        
        GroupLayout gl_overview_main = new GroupLayout(pn_overview);
        pn_overview.setLayout(gl_overview_main);
        gl_overview_main.setAutoCreateGaps(true);
        gl_overview_main.setAutoCreateContainerGaps(true);
        
        gl_overview_main.setHorizontalGroup(
            gl_overview_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_title)
            .addComponent(lb_description)
            .addComponent(pn_search)
            .addComponent(sp_table_vendors)
        );
        gl_overview_main.setVerticalGroup(
            gl_overview_main.createSequentialGroup()
            .addComponent(lb_title)
            .addComponent(lb_description)
            .addComponent(pn_search)
            .addComponent(sp_table_vendors)
        );
        
        
        /* PARTICULAR CUSTOMER PAGE */
        
        // Object initialization
        
        lb_partvend_name = new JLabel();
        lb_partvend_name.setFont(Theme.FNT_TITLE);
        
        btn_partvend_close = new ColoredButton("Đóng", Theme.CLR_PRIMARY, Color.WHITE);
        btn_partvend_close.addActionListener(this::btn_partvend_close_clicked);
        
        pn_partvend_contact = new CardPanel(Color.WHITE, Theme.POSITIVE, "Đầu mối làm việc", "-");
        pn_partvend_phone = new CardPanel(Color.WHITE, Theme.POSITIVE, "Số điện thoại", "-");
        pn_partvend_address = new CardPanel(Color.WHITE, Theme.POSITIVE, "Địa chỉ", "-");
        pn_partvend_debt = new CardPanel(Color.WHITE, Theme.NEGATIVE, "Công nợ hiện tại", "0đ");
        
        pn_partvend_statistics = new JPanel();
        
        lb_partvend_imports = new JLabel("Lịch sử đặt hàng");
        
        tb_partvend_imports = new JTable(
            new ReadOnlyTableModel(
                new String[] {
                    "Phiếu",
                    "Ngày",
                    "Tổng tiền",
                    "Đã trả",
                    "Còn nợ"
                },
                0
            )
        );
        tb_partvend_imports.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        
        TableUtils.set_cell_padding(tb_partvend_imports, Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT);
                
        sp_table_partvend_imports = new JScrollPane();
        sp_table_partvend_imports.setViewportView(tb_partvend_imports);
        
        // Statistics layout setup
        
        GroupLayout gl_partvend_statistics = new GroupLayout(pn_partvend_statistics);
        pn_partvend_statistics.setLayout(gl_partvend_statistics);
        gl_partvend_statistics.setAutoCreateGaps(true);
        
        gl_partvend_statistics.setHorizontalGroup(
            gl_partvend_statistics.createSequentialGroup()
            .addGroup(gl_partvend_statistics.createParallelGroup()
                .addComponent(pn_partvend_contact, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pn_partvend_address, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            )
            .addGroup(gl_partvend_statistics.createParallelGroup()
                .addComponent(pn_partvend_phone, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pn_partvend_debt, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)            
            )
        );
        gl_partvend_statistics.setVerticalGroup(
            gl_partvend_statistics.createSequentialGroup()
            .addGroup(gl_partvend_statistics.createParallelGroup()
                .addComponent(pn_partvend_contact)
                .addComponent(pn_partvend_phone)
            )
            .addGroup(gl_partvend_statistics.createParallelGroup()
                .addComponent(pn_partvend_address)
                .addComponent(pn_partvend_debt)
            )
        );
        
        pn_partvend = new JPanel();
        
        // Main layout setup

        GroupLayout gl_partvend_main = new GroupLayout(pn_partvend);
        pn_partvend.setLayout(gl_partvend_main);
        gl_partvend_main.setAutoCreateGaps(true);
        gl_partvend_main.setAutoCreateContainerGaps(true);
        
        gl_partvend_main.setHorizontalGroup(
            gl_partvend_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(gl_partvend_main.createSequentialGroup()
                .addComponent(lb_partvend_name)
                .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
                .addComponent(btn_partvend_close)
            )
            .addComponent(pn_partvend_statistics, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lb_partvend_imports)
            .addComponent(sp_table_partvend_imports)
        );
        gl_partvend_main.setVerticalGroup(
            gl_partvend_main.createSequentialGroup()
            .addGroup(gl_partvend_main.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_partvend_name)
                .addComponent(btn_partvend_close, 30, 30, 30)
            )
            .addGap(10, 10, 10)
            .addComponent(pn_partvend_statistics)
            .addGap(30, 30, 30)
            .addComponent(lb_partvend_imports)
            .addComponent(sp_table_partvend_imports)
        );
        
        /* COMBINED PANELS */
        
        cl_main = new CardLayout();
        
        setLayout(cl_main);
        add(pn_overview, "OVERVIEW");
        add(pn_partvend, "PARTVEND");
        
        cl_main.show(this, "OVERVIEW");
    }
    // </editor-fold>
    
    // <editor-fold defaultstate="collapsed" desc="Variable declaration">
    // Vendor overview page
    private JPanel pn_overview;
    private JPanel pn_search;
    private JLabel lb_title;
    private JLabel lb_description;
    private JLabel lb_search;
    private JLabel lb_vend_name;
    private JLabel lb_vend_contact;
    private JLabel lb_vend_phone;
    private JLabel lb_vend_address;
    private JTextField tf_vend_name;
    private JTextField tf_vend_contact;
    private JTextField tf_vend_phone;
    private JTextField tf_vend_address;
    private JButton btn_history;
    private JButton btn_add;
    private JButton btn_edit;
    private JButton btn_save;
    private JButton btn_cancel;
    private JButton btn_delete;    
    private JTable tb_vendors;
    private JScrollPane sp_table_vendors;
    
    // Particular vendor page
    private JPanel pn_partvend;
    private JButton btn_partvend_close;
    private JLabel lb_partvend_name;
    private JPanel pn_partvend_statistics;
    private CardPanel pn_partvend_contact;
    private CardPanel pn_partvend_phone;
    private CardPanel pn_partvend_address;
    private CardPanel pn_partvend_debt;
    private JLabel lb_partvend_imports;
    private JTable tb_partvend_imports;
    private JScrollPane sp_table_partvend_imports;
    
    // Combined
    private CardLayout cl_main;
    // </editor-fold>
}
