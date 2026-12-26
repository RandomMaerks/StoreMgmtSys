package StorePages;

import Accounts.Vendor;
import Addon.CalendarFrame;
import Addon.ReadOnlyTableModel;
import Addon.TableUtils;
import Addon.TextPrompt;
import Entities.Import;
import Entities.ImportLine;
import Entities.Product;
import StoreMgmtSys.Data;
import ThemedContainer.CardPanel;
import ThemedContainer.ColoredButton;
import ThemedContainer.Theme;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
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
                i.get_date_string(),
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
        get_vendor_names();
        cb_irc_vendor.setSelectedIndex(0);
        alpn_irc_imp_lines.clear();
        pn_irc_imp_lines.removeAll();
        pn_irc_imp_lines.revalidate();
        pn_irc_imp_lines.repaint();
        rb_irc_payment_fullpaid.setSelected(true);
        tf_irc_payment_amount.setText("0");
        tf_irc_payment_amount.setEditable(false);
        tf_irc_note.setText("");
        lb_irc_warning.setVisible(false);
        
        cl_main.show(this, "RECEIPT");
    }
        
    private void btn_view_clicked(ActionEvent event) {
        Import i;
        
        try {
            i = data.import_list.get(tb_imp_selected_row);
        } catch (IndexOutOfBoundsException e) {
            return;
        }
        
        lb_partimp_id.setText("Phiếu " + i.get_id());
        
        pn_partimp_vendor.set_data(i.get_vendor().get_name());
        pn_partimp_date.set_data(i.get_date_string());
        pn_partimp_total.set_data(Theme.parse_currency(i.get_amount_total()));
        pn_partimp_paid.set_data(Theme.parse_currency(i.get_amount_paid()));
        pn_partimp_debt.set_data(Theme.parse_currency(i.get_amount_debt()));
        
        DefaultTableModel model = (DefaultTableModel) this.tb_partimp_implines.getModel();
        model.setNumRows(0);
        for (ImportLine l : i.import_lines) {
            Product p = l.get_product();
            model.addRow(new Object[] {
                p.get_name(),
                l.get_quantity() + " " + p.get_unit(),
                Theme.parse_currency(p.get_purchase_price()),
                l.get_discount() + "%",
                Theme.parse_currency(l.get_total())
            });
        }
        TableUtils.adjust_table_height(tb_partimp_implines);
        
        cl_main.show(this, "PARTIMP");
    }
    
    private void btn_pay_clicked(ActionEvent event) {
        
    }
    
    private void cb_irc_vendor_selected(ActionEvent event) {
        
    }
    
    private void btn_irc_imp_date_clicked(ActionEvent event) {
        fr_irc_calendar.setVisible(true);
    }
    
    private void btn_irc_add_line_clicked(ActionEvent event) {
        ImportLinePanel pn_irc_imp_partline = new ImportLinePanel(this);
        
        alpn_irc_imp_lines.add(pn_irc_imp_partline);
        
        pn_irc_imp_lines.add(pn_irc_imp_partline);
        pn_irc_imp_lines.revalidate();
        pn_irc_imp_lines.repaint();
        
        pn_irc_imp_partline.set_callback(() -> {
            int index = pn_irc_imp_lines.getComponentZOrder(pn_irc_imp_partline);
            
            if (index != -1) {
                alpn_irc_imp_lines.remove(index);
                pn_irc_imp_lines.remove(index);
                
                pn_irc_imp_lines.revalidate();
                pn_irc_imp_lines.repaint();
                
                update_import_amount_total();
            }
        });
        
        update_import_amount_total();
    }
    
    private void btn_irc_cancel_clicked(ActionEvent event) {
        cl_main.show(this, "OVERVIEW");
    }
    
    private void btn_irc_save_clicked(ActionEvent event) {
        if (cb_irc_vendor.getSelectedIndex() == 0) {
            lb_irc_warning.setText("Vui lòng chọn nhà cung cấp.");
            lb_irc_warning.setVisible(true);
            return;
        }
        if (alpn_irc_imp_lines.size() == 0) {
            lb_irc_warning.setText("Phiếu nhập phải có ít nhất 1 dòng sản phẩm.");
            lb_irc_warning.setVisible(true);
            return;
        }
        
        Vendor vendor = (Vendor) cb_irc_vendor.getSelectedItem();
        String date = tf_irc_imp_date.getText();
        ArrayList<ImportLine> import_lines = new ArrayList<>();
        for (ImportLinePanel pn : alpn_irc_imp_lines) {
            try {
                import_lines.add(pn.get_import_line());
            } catch (Exception e) {
                lb_irc_warning.setText(e.toString());
                lb_irc_warning.setVisible(true);
                return;
            }
            
            pn.increase_product_quantity();
            pn.update_product_expiry();
        }
        String note = tf_irc_note.getText();
        
        Import new_import = new Import(date, vendor, import_lines);
        try {
            new_import.set_amount_paid(Integer.parseInt(tf_irc_payment_amount.getText()));
        } catch (Exception e) {
            lb_irc_warning.setText("Số tiền trả phải là số nguyên, đơn vị VND.");
            lb_irc_warning.setVisible(true);
            return;
        }
        new_import.set_note(note);
        new_import.update_product();
        
        data.import_list.add(new_import);
        tb_imp_selected_row = data.import_list.size() - 1;
        view_table();
        
        cl_main.show(this, "OVERVIEW");
    }
    
    private int get_import_amount_total() {
        int total = 0;
        for (ImportLinePanel pn : alpn_irc_imp_lines) {
            total += pn.get_total();
        }
        return total;
    }
    
    public void update_import_amount_total() {
        tf_irc_payment_amount.setText("" + get_import_amount_total());
        lb_irc_import_total.setText("Tổng thanh toán: " + Theme.parse_currency(get_import_amount_total()));
    }
    
    private void get_vendor_names() {
        cb_irc_vendor.removeAllItems();
        cb_irc_vendor.addItem("- Chọn nhà cung cấp -");
        for (int i = 0; i < data.vendor_list.size(); i++) {
            cb_irc_vendor.addItem(data.vendor_list.get(i));
        }
    }
    
    private void activate_payment_field(ActionEvent event) {
        if (rb_irc_payment_fullpaid.isSelected()) {
            tf_irc_payment_amount.setText("" + get_import_amount_total());
            tf_irc_payment_amount.setEditable(false);
        } else if (rb_irc_payment_partdebt.isSelected()) {
            tf_irc_payment_amount.setText("0");
            tf_irc_payment_amount.setEditable(true);
        } else if (rb_irc_payment_fulldebt.isSelected()) {
            tf_irc_payment_amount.setText("0");
            tf_irc_payment_amount.setEditable(false);
        }
    }
    
    private void btn_partimp_close_clicked(ActionEvent event) {
        cl_main.show(this, "OVERVIEW");
    }
    
    public void reset() {
        cl_main.show(this, "OVERVIEW");
        view_table();
        activate_import_action_buttons(true);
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
        tb_imports.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        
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
        
        
        /* PARTICULAR IMPORT PAGE */
        
        // Object initialization
        
        lb_partimp_id = new JLabel();
        lb_partimp_id.setFont(Theme.FNT_TITLE);
        
        btn_partimp_close = new ColoredButton("Đóng", Theme.CLR_PRIMARY, Color.WHITE);
        btn_partimp_close.addActionListener(this::btn_partimp_close_clicked);
        
        pn_partimp_vendor = new CardPanel(Color.WHITE, Theme.POSITIVE, "Nhà sản xuất", "-");
        pn_partimp_date = new CardPanel(Color.WHITE, Theme.POSITIVE, "Ngày nhập", "-");
        pn_partimp_total = new CardPanel(Color.WHITE, Theme.POSITIVE, "Tổng", "0đ");
        pn_partimp_paid = new CardPanel(Color.WHITE, Theme.POSITIVE, "Đã thanh toán", "0đ");
        pn_partimp_debt = new CardPanel(Color.WHITE, Theme.NEGATIVE, "Nợ", "0đ");
        
        pn_partimp_statistics = new JPanel();
        
        lb_partimp_implines = new JLabel("Đơn hàng gần đây");
        
        tb_partimp_implines = new JTable(
            new ReadOnlyTableModel(
                new String[] {
                    "Sản phẩm",
                    "Số lượng",
                    "Giá nhập",
                    "Chiết khẩu %",
                    "Thành tiền"
                },
                0
            )
        );
        tb_partimp_implines.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        
        TableUtils.set_cell_padding(tb_partimp_implines, Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT);
        
        DefaultTableColumnModel tbcm_partimp = (DefaultTableColumnModel) tb_partimp_implines.getColumnModel();
        tbcm_partimp.getColumn(0).setPreferredWidth(200);
        
        sp_table_partimp_implines = new JScrollPane();
        sp_table_partimp_implines.setViewportView(tb_partimp_implines);
        
        // Statistics layout setup
        
        GroupLayout gl_partimp_statistics = new GroupLayout(pn_partimp_statistics);
        pn_partimp_statistics.setLayout(gl_partimp_statistics);
        gl_partimp_statistics.setAutoCreateGaps(true);
        
        gl_partimp_statistics.setHorizontalGroup(
            gl_partimp_statistics.createSequentialGroup()
            .addGroup(gl_partimp_statistics.createParallelGroup()
                .addComponent(pn_partimp_vendor, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pn_partimp_paid, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            )
            .addGroup(gl_partimp_statistics.createParallelGroup()
                .addComponent(pn_partimp_date, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pn_partimp_debt, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)            
            )
            .addComponent(pn_partimp_total, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        gl_partimp_statistics.setVerticalGroup(
            gl_partimp_statistics.createSequentialGroup()
            .addGroup(gl_partimp_statistics.createParallelGroup()
                .addComponent(pn_partimp_vendor)
                .addComponent(pn_partimp_date)
                .addComponent(pn_partimp_total)
            )
            .addGroup(gl_partimp_statistics.createParallelGroup()
                .addComponent(pn_partimp_paid)
                .addComponent(pn_partimp_debt)
            )
        );
        
        pn_partimp = new JPanel();
        
        // Main layout setup

        GroupLayout gl_partimp_main = new GroupLayout(pn_partimp);
        pn_partimp.setLayout(gl_partimp_main);
        gl_partimp_main.setAutoCreateGaps(true);
        gl_partimp_main.setAutoCreateContainerGaps(true);
        
        gl_partimp_main.setHorizontalGroup(
            gl_partimp_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(gl_partimp_main.createSequentialGroup()
                .addComponent(lb_partimp_id)
                .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
                .addComponent(btn_partimp_close)
            )
            .addComponent(pn_partimp_statistics, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lb_partimp_implines)
            .addComponent(sp_table_partimp_implines)
        );
        gl_partimp_main.setVerticalGroup(
            gl_partimp_main.createSequentialGroup()
            .addGroup(gl_partimp_main.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_partimp_id)
                .addComponent(btn_partimp_close, 30, 30, 30)
            )
            .addGap(10, 10, 10)
            .addComponent(pn_partimp_statistics)
            .addGap(30, 30, 30)
            .addComponent(lb_partimp_implines)
            .addComponent(sp_table_partimp_implines)
        );
        
        
        /* IMPORT RECEIPT CREATOR PAGE */
        
        // Object initialization
        
        lb_irc_title = new JLabel("Tạo phiếu nhập hàng");
        lb_irc_title.setFont(Theme.FNT_TITLE);
        
        lb_irc_vendor = new JLabel("Nhà cung cấp *");
               
        cb_irc_vendor = new JComboBox();
        get_vendor_names();
        cb_irc_vendor.addActionListener(this::cb_irc_vendor_selected);
        
        lb_irc_imp_date = new JLabel("Ngày nhập");
        
        tf_irc_imp_date = new JTextField(data.get_date_string());
        tf_irc_imp_date.setEditable(false);
        
        btn_irc_imp_date = new JButton("Chọn ngày...");
        btn_irc_imp_date.addActionListener(this::btn_irc_imp_date_clicked);
        
        fr_irc_calendar = new CalendarFrame(tf_irc_imp_date);
        
        pn_irc_imp_lines = new JPanel();
        BoxLayout bl_irc_imp_lines = new BoxLayout(pn_irc_imp_lines, BoxLayout.PAGE_AXIS);
        pn_irc_imp_lines.setLayout(bl_irc_imp_lines);
        JScrollPane sp_irc_imp_lines = new JScrollPane(pn_irc_imp_lines);
        
        alpn_irc_imp_lines = new ArrayList<>();
        
        pn_irc_imports = new JPanel();
        pn_irc_imports.setBackground(Color.LIGHT_GRAY);
        
        btn_irc_add_line = new JButton("Thêm dòng");
        btn_irc_add_line.addActionListener(this::btn_irc_add_line_clicked);
        
        lb_irc_payment = new JLabel("Thanh toán cho nhà cung cấp");
        
        rb_irc_payment_fullpaid = new JRadioButton("Đã thanh toán", true);
        rb_irc_payment_partdebt = new JRadioButton("Nợ một phần");
        rb_irc_payment_fulldebt = new JRadioButton("Nợ toàn bộ");
        
        rb_irc_payment_fullpaid.addActionListener(this::activate_payment_field);
        rb_irc_payment_partdebt.addActionListener(this::activate_payment_field);
        rb_irc_payment_fulldebt.addActionListener(this::activate_payment_field);
        
        lb_irc_payment_amount = new JLabel("Số tiền đã trả (đ)");
        tf_irc_payment_amount = new JTextField("0");
        
        tf_irc_payment_amount.setEditable(false);
        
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
            .addComponent(sp_irc_imp_lines)
            .addComponent(btn_irc_add_line)
        );
        gl_irc_imports.setVerticalGroup(
            gl_irc_imports.createSequentialGroup()
            .addComponent(sp_irc_imp_lines, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE, Short.MAX_VALUE)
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
                .addComponent(pn_irc_imports, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            )
            .addGroup(gl_irc_main.createParallelGroup()
                .addComponent(lb_irc_payment)
                .addGroup(gl_irc_main.createSequentialGroup()
                    .addComponent(rb_irc_payment_fullpaid)
                    .addGap(10, 10, 10)
                    .addComponent(rb_irc_payment_partdebt)
                    .addGap(10, 10, 10)
                    .addComponent(rb_irc_payment_fulldebt)
                    .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
                    .addComponent(lb_irc_payment_amount)
                    .addComponent(tf_irc_payment_amount, 150, 150, 150)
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
                .addComponent(cb_irc_vendor, 30, 30, 30)
            )
            .addGap(10, 10, 10)
            .addGroup(gl_irc_main.createSequentialGroup()
                .addComponent(lb_irc_imp_date)
                .addGroup(gl_irc_main.createParallelGroup()
                    .addComponent(tf_irc_imp_date, 30, 30, 30)
                    .addComponent(btn_irc_imp_date, 30, 30, 30)
                )
                .addComponent(pn_irc_imports)
            )
            .addGap(10, 10, 10)
            .addGroup(gl_irc_main.createSequentialGroup()
                .addComponent(lb_irc_payment)
                .addGroup(gl_irc_main.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(rb_irc_payment_fullpaid)
                    .addComponent(rb_irc_payment_partdebt)
                    .addComponent(rb_irc_payment_fulldebt)
                    .addComponent(lb_irc_payment_amount)
                    .addComponent(tf_irc_payment_amount)
                )
            )
            .addGap(10, 10, 10)
            .addGroup(gl_irc_main.createSequentialGroup()
                .addComponent(lb_irc_note)
                .addComponent(tf_irc_note, 30, 30, 30)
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
        add(pn_partimp, "PARTIMP");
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
    
    // Particular import page
    private JPanel pn_partimp;
    private JButton btn_partimp_close;
    private JLabel lb_partimp_id;
    private JPanel pn_partimp_statistics;
    private CardPanel pn_partimp_vendor;
    private CardPanel pn_partimp_date;
    private CardPanel pn_partimp_total;
    private CardPanel pn_partimp_paid;
    private CardPanel pn_partimp_debt;
    private JLabel lb_partimp_implines;
    private JTable tb_partimp_implines;
    private JScrollPane sp_table_partimp_implines;
    
    // Import receipt creator page
    private JPanel pn_receipt_creator;
    private JLabel lb_irc_title;
    private JLabel lb_irc_vendor;
    private JComboBox cb_irc_vendor;
    private JLabel lb_irc_imp_date;
    private JTextField tf_irc_imp_date;
    private JButton btn_irc_imp_date;
    private JFrame fr_irc_calendar;
    public JPanel pn_irc_imp_lines;
    public ArrayList<ImportLinePanel> alpn_irc_imp_lines;
    private JPanel pn_irc_imports;
    private JButton btn_irc_add_line;
    private JLabel lb_irc_payment;
    private JRadioButton rb_irc_payment_fullpaid;
    private JRadioButton rb_irc_payment_partdebt;
    private JRadioButton rb_irc_payment_fulldebt;
    private JLabel lb_irc_payment_amount;
    private JTextField tf_irc_payment_amount;
    private JLabel lb_irc_note;
    private JTextField tf_irc_note;
    private JLabel lb_irc_import_total;
    private JButton btn_irc_cancel;
    private JButton btn_irc_save;
    public JLabel lb_irc_warning;
    
    // Combined
    private CardLayout cl_main;
}

class ImportLinePanel extends JPanel {
    protected ImportProduct main = null;
    
    public JComboBox cb_partline_product;
    public JTextField tf_partline_quantity;
    public JTextField tf_partline_purchase_price;
    public JTextField tf_partline_discount;
    public JTextField tf_partline_expiry;
    public JButton btn_partline_expiry;
    public JLabel lb_partline_total;
    public JButton btn_partline_delete;
    
    public ImportLinePanel(ImportProduct main) {
        this.main = main;
        Data data = main.data;
        
        setMaximumSize(new java.awt.Dimension(Short.MAX_VALUE, 30));
        
        setBorder(BorderFactory.createEmptyBorder(Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT));
        
        cb_partline_product = new JComboBox();
        cb_partline_product.setPreferredSize(new java.awt.Dimension(200, 10));
        cb_partline_product.addItem("- Chọn sản phẩm -");
        for (int i = 0; i < data.product_list.size(); i++) {
            cb_partline_product.addItem(data.product_list.get(i));
        }
        
        tf_partline_quantity = new JTextField();
        tf_partline_purchase_price = new JTextField();
        tf_partline_discount = new JTextField();
        tf_partline_expiry = new JTextField();
        
        btn_partline_expiry = new JButton("Chọn");
        btn_partline_expiry.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                JFrame fr_partline_expiry = new CalendarFrame(tf_partline_expiry);
                fr_partline_expiry.setVisible(true);
            }
        });
        
        tf_partline_purchase_price.setEditable(false);
        tf_partline_expiry.setEditable(false);
        
        TextPrompt tp_partline_quantity = new TextPrompt("Số lượng", tf_partline_quantity);
        TextPrompt tp_partline_purchase_price = new TextPrompt("Giá nhập (đ)", tf_partline_purchase_price);
        TextPrompt tp_partline_discount = new TextPrompt("Chiết khẩu (%)", tf_partline_discount);
        TextPrompt tp_partline_expiry = new TextPrompt("Hạn dùng", tf_partline_expiry);
        
        lb_partline_total = new JLabel("0đ");
        lb_partline_total.setPreferredSize(new java.awt.Dimension(100, 10));
        lb_partline_total.setHorizontalAlignment(SwingConstants.RIGHT);
        
        btn_partline_delete = new JButton("×");
        
        cb_partline_product.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                if (cb_partline_product.getSelectedIndex() == 0) return;
                
                Product product = (Product) cb_partline_product.getSelectedItem();
                
                tf_partline_quantity.setText("1");
                tf_partline_purchase_price.setText("" + product.get_purchase_price());
                tf_partline_discount.setText("0");
                
                update_total();
            }
        });
        
        DocumentListener listener = new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent event) { update_total(); }
            @Override public void removeUpdate(DocumentEvent event) { update_total(); }
            @Override public void changedUpdate(DocumentEvent event) { update_total(); }
        };
        
        tf_partline_quantity.getDocument().addDocumentListener(listener);
        tf_partline_purchase_price.getDocument().addDocumentListener(listener);
        tf_partline_discount.getDocument().addDocumentListener(listener);
        
        BoxLayout bl_partline = new BoxLayout(this, BoxLayout.LINE_AXIS);
        setLayout(bl_partline);
        
        add(cb_partline_product);
        add(Box.createRigidArea(new java.awt.Dimension(5, 0)));
        add(tf_partline_quantity);
        add(Box.createRigidArea(new java.awt.Dimension(5, 0)));
        add(tf_partline_purchase_price);
        add(Box.createRigidArea(new java.awt.Dimension(5, 0)));
        add(tf_partline_discount);
        add(Box.createRigidArea(new java.awt.Dimension(5, 0)));
        add(tf_partline_expiry);
        add(btn_partline_expiry);
        add(Box.createRigidArea(new java.awt.Dimension(5, 0)));
        add(lb_partline_total);
        add(Box.createRigidArea(new java.awt.Dimension(5, 0)));
        add(btn_partline_delete);
    }
    
    public int get_total() {
        try {
            int quantity = Integer.parseInt(tf_partline_quantity.getText());
            int price = Integer.parseInt(tf_partline_purchase_price.getText());
            double discount = Double.parseDouble(tf_partline_discount.getText());

            return quantity * (int) (price * (1 - discount / 100.0));
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    private void update_total() {
        lb_partline_total.setText(Theme.parse_currency(get_total()));
        main.update_import_amount_total();
    };
    
    public void set_callback(Runnable callback) {
        btn_partline_delete.addActionListener(e -> callback.run());
    }
    
    public ImportLine get_import_line() throws Exception {
        if (cb_partline_product.getSelectedIndex() == 0) {
            throw new Exception("Vui lòng chọn sản phẩm.");
        }
        
        Product new_product = (Product) cb_partline_product.getSelectedItem();
        int quantity = Integer.parseInt(tf_partline_quantity.getText());
        double discount = Double.parseDouble(tf_partline_discount.getText());
        String expiry = tf_partline_expiry.getText();
        
        if (expiry.isEmpty()) {
            throw new Exception("Vui lòng đặt hạn dùng cho sản phẩm " + new_product.get_name() + ".");
        }
        
        return new ImportLine(new_product, quantity, discount, expiry);
    }
    
    public void increase_product_quantity() {
        Product p = (Product) cb_partline_product.getSelectedItem();
        int line_quantity = Integer.parseInt(tf_partline_quantity.getText());
        p.set_quantity(p.get_quantity() + line_quantity);
    }
    
    public void update_product_expiry() {
        Product p = (Product) cb_partline_product.getSelectedItem();
        String expiry = tf_partline_expiry.getText();
        p.set_expiry(expiry);
    }
}