package StorePages;

import Accounts.Customer;
import Addon.MultiLineTableCellRenderer;
import Addon.ReadOnlyTableModel;
import Addon.TableUtils;
import Entities.Invoice;
import StoreMgmtSys.Data;
import ThemedContainer.CardPanel;
import ThemedContainer.ColoredButton;
import ThemedContainer.Theme;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.table.*;

public class CustomerMgmt extends JPanel {
    protected Data data = null;
    private static int tb_cust_selected_row = 0;
    
    public CustomerMgmt(Data data) {
        this.data = data;
        init_components();
    
        activate_text_field(false);
        
        view_selected_row_data();
        view_table();
    }
    
    private void view_selected_row_data() {
        try {
            Customer c = data.customer_list.get(tb_cust_selected_row);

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
        for (Customer c : data.customer_list) {
            model.addRow(new Object[] {
                n++,
                c.get_name(),
                c.get_phone(),
                c.get_rank(),
                c.get_invoice_count(),
                Theme.parse_currency(c.get_total_spending()),
                c.get_points(),
                Theme.parse_currency(c.get_debt())
            });
        }
        TableUtils.adjust_table_height(tb_customers);
        try {
            tb_customers.setRowSelectionInterval(tb_cust_selected_row, tb_cust_selected_row);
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
    
    private void set_selected_customer_data(Customer c) {
        c.set_name(this.tf_cust_name.getText());
        c.set_phone(this.tf_cust_phone.getText());
        c.set_address(this.tf_cust_address.getText());
        c.set_birthday(this.tf_cust_birthday.getText());
    }
    
    private void tb_customers_mouse_clicked(MouseEvent event) {
        tb_cust_selected_row = this.tb_customers.getSelectedRow();
        view_selected_row_data();
    }
    
    private void tb_customers_key_released(KeyEvent event) {
        tb_cust_selected_row = this.tb_customers.getSelectedRow();
        view_selected_row_data();
    }
   
    private void btn_add_clicked(ActionEvent event) {
        Customer new_customer = new Customer();
        data.customer_list.add(new_customer);
        tb_cust_selected_row = data.customer_list.size() - 1;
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
        Customer c = data.customer_list.get(tb_cust_selected_row);
        set_selected_customer_data(c);
        
        view_selected_row_data();
        view_table();
        
        activate_text_field(false);
    }
    
    private void btn_cancel_clicked(ActionEvent event) {
        view_selected_row_data();
    }
    
    private void btn_delete_clicked(ActionEvent event) {
        String tcust_name = this.tf_cust_name.getText();
        
        int option = JOptionPane.showConfirmDialog(
            this,
            "Bạn có muốn xoá khách hàng '" + tcust_name + "' không?",
            "Xoá khách hàng",
            JOptionPane.YES_NO_OPTION
        );
        
        if (option == JOptionPane.YES_NO_OPTION) {
            data.customer_list.remove(tb_cust_selected_row);
            if (tb_cust_selected_row > data.customer_list.size() - 1) tb_cust_selected_row--;
            if (tb_cust_selected_row < 0) tb_cust_selected_row = 0;
            
            view_selected_row_data();
            view_table();
        }
    }
    
    private void btn_history_clicked(ActionEvent event) {
        Customer c;
        
        try {
            c = data.customer_list.get(tb_cust_selected_row);
        } catch (IndexOutOfBoundsException e) {
            return;
        }
        
        lb_partcust_name.setText(c.get_name());
        
        pn_partcust_rank.set_data(c.get_rank());
        pn_partcust_invoices.set_data("" + c.get_invoice_count());
        pn_partcust_spending.set_data(Theme.parse_currency(c.get_total_spending()));
        pn_partcust_points.set_data("" + c.get_points());
        pn_partcust_debt.set_data(Theme.parse_currency(c.get_debt()));
        
        DefaultTableModel model = (DefaultTableModel) this.tb_partcust_invoices.getModel();
        model.setNumRows(0);
        int n = 1;
        for (Invoice i : c.invoices) {
            model.addRow(new Object[] {
                n++,
                i.get_date_string(),
                i.get_product_list(),
                Theme.parse_currency(i.get_total()),
            });
        }
        TableUtils.adjust_table_height(tb_partcust_invoices);
        
        cl_main.show(this, "PARTCUST");
    }
    
    private void btn_partcust_close_clicked(ActionEvent event) {
        cl_main.show(this, "OVERVIEW");
    }
    
    public void reset() {
        cl_main.show(this, "OVERVIEW");
        activate_text_field(false);
        view_table();
        view_selected_row_data();
    }
    
    // <editor-fold defaultstate="collapsed" desc="UI component initialization">  
    @SuppressWarnings("unchecked")
    private void init_components() {
        /* MAIN CUSTOMER OVERVIEW PAGE */
        
        // Object initialization    
        
        pn_search = new JPanel();
        pn_search.setBackground(Color.LIGHT_GRAY);
        
        lb_title = new JLabel("Khách hàng & Tích điểm");
        lb_title.setFont(Theme.FNT_TITLE);
        
        lb_description = new JLabel(
            "1 điểm cho mỗi 10.000đ  —  " +
            "Hạng: Bạc từ 500.000đ (giảm 1%), Vàng từ 2.000.000đ (giảm 3%), Kim cương từ 5.000.000đ (giảm 5%)"
        );
        lb_description.setForeground(Theme.CLR_SUBTITLE);
        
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
        
        tb_customers = new JTable(
            new ReadOnlyTableModel(
                new String[] {
                    "STT",
                    "Họ tên",
                    "Điện thoại",
                    "Hạng",
                    "Số đơn",
                    "Tổng chi tiêu",
                    "Điểm",
                    "Công nợ"
                },
                0
            )
        );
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
        tb_customers.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        
        TableUtils.set_cell_padding(tb_customers, Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT);
        
        DefaultTableColumnModel tbcm_customer = (DefaultTableColumnModel) tb_customers.getColumnModel();
        tbcm_customer.getColumn(0).setPreferredWidth(5);
        tbcm_customer.getColumn(1).setPreferredWidth(150);
        tbcm_customer.getColumn(4).setPreferredWidth(5);
        tbcm_customer.getColumn(6).setPreferredWidth(5);
        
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
            .addComponent(sp_table_customers)
        );
        gl_overview_main.setVerticalGroup(
            gl_overview_main.createSequentialGroup()
            .addComponent(lb_title)
            .addComponent(lb_description)
            .addComponent(pn_search)
            .addComponent(sp_table_customers)
        );
        
        
        /* PARTICULAR CUSTOMER PAGE */
        
        // Object initialization
        
        lb_partcust_name = new JLabel();
        lb_partcust_name.setFont(Theme.FNT_TITLE);
        
        btn_partcust_close = new ColoredButton("Đóng", Theme.CLR_PRIMARY, Color.WHITE);
        btn_partcust_close.addActionListener(this::btn_partcust_close_clicked);
        
        pn_partcust_rank = new CardPanel(Color.WHITE, Theme.POSITIVE, "Hạng", "Thành viên");
        pn_partcust_invoices = new CardPanel(Color.WHITE, Theme.POSITIVE, "Số đơn", "0");
        pn_partcust_spending = new CardPanel(Color.WHITE, Theme.POSITIVE, "Tổng chi tiêu", "0đ");
        pn_partcust_points = new CardPanel(Color.WHITE, Theme.POSITIVE, "Điểm", "0");
        pn_partcust_debt = new CardPanel(Color.WHITE, Theme.NEGATIVE, "Công nợ", "0đ");
        
        pn_partcust_statistics = new JPanel();
        
        lb_partcust_invoices = new JLabel("Đơn hàng gần đây");
        
        tb_partcust_invoices = new JTable(
            new ReadOnlyTableModel(
                new String[] {
                    "Hoá đơn",
                    "Thời gian",
                    "Sản phẩm",
                    "Tổng",
                    "Thanh toán"
                },
                0
            )
        );
        tb_partcust_invoices.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        tb_partcust_invoices.getColumnModel().getColumn(2).setCellRenderer(new MultiLineTableCellRenderer());
        
        TableUtils.set_cell_padding(tb_partcust_invoices, Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT);
        
        DefaultTableColumnModel tbcm_partcust = (DefaultTableColumnModel) tb_partcust_invoices.getColumnModel();
        tbcm_partcust.getColumn(0).setPreferredWidth(5);
        tbcm_partcust.getColumn(2).setPreferredWidth(200);
        
        sp_table_partcust_invoices = new JScrollPane();
        sp_table_partcust_invoices.setViewportView(tb_partcust_invoices);
        
        // Statistics layout setup
        
        GroupLayout gl_partcust_statistics = new GroupLayout(pn_partcust_statistics);
        pn_partcust_statistics.setLayout(gl_partcust_statistics);
        gl_partcust_statistics.setAutoCreateGaps(true);
        
        gl_partcust_statistics.setHorizontalGroup(
            gl_partcust_statistics.createSequentialGroup()
            .addGroup(gl_partcust_statistics.createParallelGroup()
                .addComponent(pn_partcust_rank, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pn_partcust_points, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            )
            .addGroup(gl_partcust_statistics.createParallelGroup()
                .addComponent(pn_partcust_invoices, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pn_partcust_debt, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)            
            )
            .addComponent(pn_partcust_spending, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        gl_partcust_statistics.setVerticalGroup(
            gl_partcust_statistics.createSequentialGroup()
            .addGroup(gl_partcust_statistics.createParallelGroup()
                .addComponent(pn_partcust_rank)
                .addComponent(pn_partcust_invoices)
                .addComponent(pn_partcust_spending)
            )
            .addGroup(gl_partcust_statistics.createParallelGroup()
                .addComponent(pn_partcust_points)
                .addComponent(pn_partcust_debt)
            )
        );
        
        pn_partcust = new JPanel();
        
        // Main layout setup

        GroupLayout gl_partcust_main = new GroupLayout(pn_partcust);
        pn_partcust.setLayout(gl_partcust_main);
        gl_partcust_main.setAutoCreateGaps(true);
        gl_partcust_main.setAutoCreateContainerGaps(true);
        
        gl_partcust_main.setHorizontalGroup(
            gl_partcust_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(gl_partcust_main.createSequentialGroup()
                .addComponent(lb_partcust_name)
                .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
                .addComponent(btn_partcust_close)
            )
            .addComponent(pn_partcust_statistics, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lb_partcust_invoices)
            .addComponent(sp_table_partcust_invoices)
        );
        gl_partcust_main.setVerticalGroup(
            gl_partcust_main.createSequentialGroup()
            .addGroup(gl_partcust_main.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_partcust_name)
                .addComponent(btn_partcust_close, 30, 30, 30)
            )
            .addGap(10, 10, 10)
            .addComponent(pn_partcust_statistics)
            .addGap(30, 30, 30)
            .addComponent(lb_partcust_invoices)
            .addComponent(sp_table_partcust_invoices)
        );
        
        /* COMBINED PANELS */
        
        cl_main = new CardLayout();
        
        setLayout(cl_main);
        add(pn_overview, "OVERVIEW");
        add(pn_partcust, "PARTCUST");
        
        cl_main.show(this, "OVERVIEW");
    }
    // </editor-fold>
    
    // <editor-fold defaultstate="collapsed" desc="Variable declaration">
    // Customer overview page
    private JPanel pn_overview;
    private JPanel pn_search;
    private JLabel lb_title;
    private JLabel lb_description;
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
    
    // Particular customer page
    private JPanel pn_partcust;
    private JButton btn_partcust_close;
    private JLabel lb_partcust_name;
    private JPanel pn_partcust_statistics;
    private CardPanel pn_partcust_rank;
    private CardPanel pn_partcust_invoices;
    private CardPanel pn_partcust_spending;
    private CardPanel pn_partcust_points;
    private CardPanel pn_partcust_debt;
    private JLabel lb_partcust_invoices;
    private JTable tb_partcust_invoices;
    private JScrollPane sp_table_partcust_invoices;
    
    // Combined
    private CardLayout cl_main;
    // </editor-fold>
}
