package StorePages;

import Addon.Calendar;
import Addon.ReadOnlyTableModel;
import Addon.TableUtils;
import Entities.Import;
import StoreMgmtSys.Data;
import ThemedContainer.ColoredButton;
import ThemedContainer.Theme;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;

public class ImportProduct extends JPanel {
    protected Data data = null;
    private static int tb_imp_selected_row = 0;
    
    public ImportProduct(Data data) {
        this.data = data;
        init_components();
        
        view_table();
        activate_import_action_buttons(true);
    }
    
    private void view_table() {      
        DefaultTableModel model = (DefaultTableModel) this.tb_imports.getModel();
        model.setNumRows(0);
        for (Import i : data.import_list) {
            model.addRow(new Object[] {
                i.get_id(),
                i.get_date(),
                i.get_vendor().get_name(),
                Theme.parse_currency(i.get_amount_total()),
                Theme.parse_currency(i.get_amount_paid()),
                i.get_status()
            });
        }
        TableUtils.adjust_table_height(tb_imports);
        
        try {
            tb_imports.setRowSelectionInterval(tb_imp_selected_row, tb_imp_selected_row);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }
    
    private void activate_import_action_buttons(boolean checked) {
        this.btn_view.setEnabled(checked);
        try {
            Import selected_import = data.import_list.get(tb_imp_selected_row);
            boolean has_debt = selected_import.get_amount_debt() > 0;
            this.btn_pay.setEnabled(checked && has_debt);
        } catch (IndexOutOfBoundsException e) {
            return;
        }
    }
    
    private void tb_imports_mouse_clicked(MouseEvent event) {
        tb_imp_selected_row = this.tb_imports.getSelectedRow();
        activate_import_action_buttons(true);
    }
    
    private void tb_products_key_released(KeyEvent event) {
        tb_imp_selected_row = this.tb_imports.getSelectedRow();
        activate_import_action_buttons(true);
    }
    
    private void btn_add_clicked(ActionEvent event) {
        cl_main.show(this, "RECEIPT");
    }
        
    private void btn_view_clicked(ActionEvent event) {
        
    }
    
    private void btn_pay_clicked(ActionEvent event) {
        
    }
    
    private void cb_irc_vendor_selected(ActionEvent event) {
        
    }
    
    private void btn_irc_imp_date_clicked(ActionEvent event) {
        fr_irc_calendar.setVisible(true);
    }
    
    private void btn_irc_add_line_clicked(ActionEvent event) {
        
    }
    
    private void btn_irc_cancel_clicked(ActionEvent event) {
        cl_main.show(this, "OVERVIEW");
    }
    
    private void btn_irc_save_clicked(ActionEvent event) {
        cl_main.show(this, "OVERVIEW");
    }
    
    
    private void get_vendor_names() {
        cb_irc_vendor.addItem("- Chọn nhà cung cấp -");
        for (int i = 0; i < data.vendor_list.size(); i++) {
            cb_irc_vendor.addItem(data.vendor_list.get(i).get_name());
        }
    }
    
    @SuppressWarnings("unchecked")
    private void init_components() {
        /* MAIN IMPORT PAGE */
        
        // Object initialization
        
        lb_title = new JLabel("Nhập hàng");
        lb_title.setFont(Theme.FNT_TITLE);
        
        lb_description = new JLabel("Phiếu nhập hàng từ nhà cung cấp");
        lb_description.setForeground(Theme.CLR_SUBTITLE);
        
        btn_add = new ColoredButton("Tạo phiếu nhập", Theme.CLR_PRIMARY, Color.WHITE);
        btn_add.addActionListener(this::btn_add_clicked);
        
        btn_view = new JButton("Xem");
        btn_view.addActionListener(this::btn_view_clicked);
        
        btn_pay = new JButton("Trả nợ");
        btn_pay.addActionListener(this::btn_pay_clicked);        
        
        tb_imports = new JTable(
            new ReadOnlyTableModel(
                new String[] {
                    "Phiếu",
                    "Ngày",
                    "Nhà cung cấp",
                    "Tổng tiền",
                    "Đã thanh toán",
                    "Tình trạng",
                },
                0
            )
        );        
        tb_imports.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                tb_imports_mouse_clicked(event);
            }
        });
        tb_imports.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent event) {
                tb_products_key_released(event);
            }
        });
        tb_imports.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        
        DefaultTableColumnModel tbcm_products = (DefaultTableColumnModel) tb_imports.getColumnModel();
        tbcm_products.getColumn(0).setPreferredWidth(5);
        tbcm_products.getColumn(1).setPreferredWidth(5);
        tbcm_products.getColumn(2).setPreferredWidth(150);
        tbcm_products.getColumn(3).setPreferredWidth(10);
        tbcm_products.getColumn(4).setPreferredWidth(10);
        tbcm_products.getColumn(5).setPreferredWidth(10);
        
        TableUtils.set_cell_padding(tb_imports, Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT);
        
        sp_table_imports = new JScrollPane();
        sp_table_imports.setViewportView(tb_imports);
        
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
                .addComponent(btn_view)
                .addComponent(btn_pay)
                .addComponent(btn_add)
            )
            .addComponent(sp_table_imports)
        );
        gl_overview_main.setVerticalGroup(
            gl_overview_main.createSequentialGroup()
            .addComponent(lb_title)
            .addGroup(gl_overview_main.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_description)
                .addComponent(btn_view, 30, 30, 30)
                .addComponent(btn_pay, 30, 30, 30)
                .addComponent(btn_add, 30, 30, 30)
            )
            .addComponent(sp_table_imports)
        );
        
        
        /* IMPORT RECEIPT CREATOR PAGE */
        
        // Object initialization
        
        lb_irc_title = new JLabel("Tạo phiếu nhập hàng");
        lb_irc_title.setFont(Theme.FNT_TITLE);
        
        lb_irc_vendor = new JLabel("Nhà cung cấp *");
               
        cb_irc_vendor = new JComboBox();
        get_vendor_names();
        cb_irc_vendor.setSelectedIndex(0);
        cb_irc_vendor.addActionListener(this::cb_irc_vendor_selected);
        
        lb_irc_imp_date = new JLabel("Ngày nhập");
        
        tf_irc_imp_date = new JTextField(data.get_date());
        tf_irc_imp_date.setEditable(false);
        
        btn_irc_imp_date = new JButton("Chọn ngày...");
        btn_irc_imp_date.addActionListener(this::btn_irc_imp_date_clicked);
        
        fr_irc_calendar = new Calendar(tf_irc_imp_date);
        
        pn_irc_imp_line = new JPanel();
        
        pn_irc_imports = new JPanel();
        pn_irc_imports.setBackground(Color.LIGHT_GRAY);
        
        btn_irc_add_line = new JButton("Thêm dòng");
        btn_irc_add_line.addActionListener(this::btn_irc_add_line_clicked);
        
        lb_irc_payment = new JLabel("Thanh toán cho nhà cung cấp");
        
        rb_irc_payment_fullpaid = new JRadioButton("Đã thanh toán", true);
        rb_irc_payment_partdebt = new JRadioButton("Nợ một phần");
        rb_irc_payment_fulldebt = new JRadioButton("Nợ toàn bộ");
        
        ButtonGroup btngr_irc_payment = new ButtonGroup();
        btngr_irc_payment.add(rb_irc_payment_fullpaid);
        btngr_irc_payment.add(rb_irc_payment_partdebt);
        btngr_irc_payment.add(rb_irc_payment_fulldebt);
        
        lb_irc_note = new JLabel("Ghi chú");
        tf_irc_note = new JTextField();
        
        lb_irc_import_total = new JLabel("Tổng thanh toán: 0đ");
        lb_irc_import_total.setFont(Theme.FNT_TITLE);
        
        btn_irc_cancel = new JButton("Huỷ");
        btn_irc_cancel.addActionListener(this::btn_irc_cancel_clicked);
        
        btn_irc_save = new ColoredButton("Lưu phiếu nhập", Theme.CLR_PRIMARY, Color.WHITE);
        btn_irc_save.addActionListener(this::btn_irc_save_clicked);
        
        lb_irc_warning = new JLabel();
        lb_irc_warning.setForeground(Color.RED);
        
        pn_receipt_creator = new JPanel();
        
        // Import lines layout setup
        
        GroupLayout gl_irc_imports = new GroupLayout(pn_irc_imports);
        pn_irc_imports.setLayout(gl_irc_imports);
        gl_irc_imports.setAutoCreateGaps(true);
        gl_irc_imports.setAutoCreateContainerGaps(true);
        
        gl_irc_imports.setHorizontalGroup(
            gl_irc_imports.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(pn_irc_imp_line)
            .addComponent(btn_irc_add_line)
        );
        gl_irc_imports.setVerticalGroup(
            gl_irc_imports.createSequentialGroup()
            .addComponent(pn_irc_imp_line)
            .addComponent(btn_irc_add_line)
        );
        
        // Main layout setup
        
        GroupLayout gl_irc_main = new GroupLayout(pn_receipt_creator);
        pn_receipt_creator.setLayout(gl_irc_main);
        gl_irc_main.setAutoCreateGaps(true);
        gl_irc_main.setAutoCreateContainerGaps(true);
        
        gl_irc_main.setHorizontalGroup(
            gl_irc_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_irc_title)
            .addGroup(gl_irc_main.createParallelGroup()
                .addComponent(lb_irc_vendor)
                .addComponent(cb_irc_vendor)
            )
            .addGroup(gl_irc_main.createParallelGroup()
                .addComponent(lb_irc_imp_date)
                .addGroup(gl_irc_main.createSequentialGroup()
                    .addComponent(tf_irc_imp_date)
                    .addComponent(btn_irc_imp_date)
                )
                .addComponent(pn_irc_imports)
            )
            .addGroup(gl_irc_main.createParallelGroup()
                .addComponent(lb_irc_payment)
                .addGroup(gl_irc_main.createSequentialGroup()
                    .addComponent(rb_irc_payment_fullpaid)
                    .addGap(10, 10, 10)
                    .addComponent(rb_irc_payment_partdebt)
                    .addGap(10, 10, 10)
                    .addComponent(rb_irc_payment_fulldebt)
                )
            )
            .addGroup(gl_irc_main.createParallelGroup()
                .addComponent(lb_irc_note)
                .addComponent(tf_irc_note)
            )
            .addGroup(gl_irc_main.createSequentialGroup()
                .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
                .addComponent(lb_irc_import_total)
            )
            .addGroup(gl_irc_main.createSequentialGroup()
                .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
                .addComponent(lb_irc_warning)
                .addComponent(btn_irc_cancel)
                .addComponent(btn_irc_save)
            )
        );
        gl_irc_main.setVerticalGroup(
            gl_irc_main.createSequentialGroup()
            .addComponent(lb_irc_title)
            .addGroup(gl_irc_main.createSequentialGroup()
                .addComponent(lb_irc_vendor)
                .addComponent(cb_irc_vendor)
            )
            .addGap(10, 10, 10)
            .addGroup(gl_irc_main.createSequentialGroup()
                .addComponent(lb_irc_imp_date)
                .addGroup(gl_irc_main.createParallelGroup()
                    .addComponent(tf_irc_imp_date)
                    .addComponent(btn_irc_imp_date)
                )
                .addComponent(pn_irc_imports)
            )
            .addGap(10, 10, 10)
            .addGroup(gl_irc_main.createSequentialGroup()
                .addComponent(lb_irc_payment)
                .addGroup(gl_irc_main.createParallelGroup()
                    .addComponent(rb_irc_payment_fullpaid)
                    .addComponent(rb_irc_payment_partdebt)
                    .addComponent(rb_irc_payment_fulldebt)
                )
            )
            .addGap(10, 10, 10)
            .addGroup(gl_irc_main.createSequentialGroup()
                .addComponent(lb_irc_note)
                .addComponent(tf_irc_note)
            )
            .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
            .addComponent(lb_irc_import_total)
            .addGroup(gl_irc_main.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(lb_irc_warning)
                .addComponent(btn_irc_cancel, 30, 30, 30)
                .addComponent(btn_irc_save, 30, 30, 30)
            )
        );
        
        
        /* COMBINED PANELS */
        
        cl_main = new CardLayout();
        
        setLayout(cl_main);
        add(pn_overview, "OVERVIEW");
        add(pn_receipt_creator, "RECEIPT");
        
        cl_main.show(this, "OVERVIEW");
    }
    
    // Import overview page
    private JPanel pn_overview;
    private JLabel lb_title;
    private JLabel lb_description;
    private JButton btn_add;
    private JButton btn_view;
    private JButton btn_pay;
    private JTable tb_imports;
    private JScrollPane sp_table_imports;
    
    // Import receipt creator page
    private JPanel pn_receipt_creator;
    private JLabel lb_irc_title;
    private JLabel lb_irc_vendor;
    private JComboBox cb_irc_vendor;
    private JLabel lb_irc_imp_date;
    private JTextField tf_irc_imp_date;
    private JButton btn_irc_imp_date;
    private JFrame fr_irc_calendar;
    private JPanel pn_irc_imp_line;
    private JPanel pn_irc_imports;
    private JButton btn_irc_add_line;
    private JLabel lb_irc_payment;
    private JRadioButton rb_irc_payment_fullpaid;
    private JRadioButton rb_irc_payment_partdebt;
    private JRadioButton rb_irc_payment_fulldebt;
    private JLabel lb_irc_note;
    private JTextField tf_irc_note;
    private JLabel lb_irc_import_total;
    private JButton btn_irc_cancel;
    private JButton btn_irc_save;
    private JLabel lb_irc_warning;
    
    // Combined
    private CardLayout cl_main;
}

