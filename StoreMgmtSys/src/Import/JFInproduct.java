/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Import;

import Import.Import;
import Addon.TableUtils;
import java.awt.Color;
import java.awt.event.*;
import java.util.ArrayList;
import ThemedContainer.Theme;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author Admin
 */
public class JFInproduct extends JPanel {
    List<Import> import_list = new ArrayList<>();
    
    private static int selected_row = 0;
    
    
    
    
    public JFInproduct() {
        init_components();
        
        import_list.add(new Import("ABC1272436","26/03/2025","Đại lý Bánh kẹo DucDuc",260307,260307,"Đã thanh toán"));
        import_list.add(new Import("ABC1272489","18/12/2025","Công ty CP Thạch rau câu Bảo Bảo",191207,100000,"Thanh toán 1 phần"));
        import_list.add(new Import("ABC1272393","17/09/2025","Công ty nước giải khát Ngọc Ánh",191207,0,"Chưa thanh toán"));

    }
    
    public void view_selected_row_data() {
        try {
            Import i = import_list.get(selected_row);

            this.tf_imp_id.setText(i.get_id());
            this.tf_imp_date.setText(i.get_date());
            this.tf_imp_name_product.setText(i.get_name());
            this.tf_imp_amount_total.setText("" + i.get_amount_total());
            this.tf_imp_amount_paid.setText("" + i.get_amount_paid());
            this.tf_imp_status.setText(i.get_status());
        } catch (IndexOutOfBoundsException e) {
            this.tf_imp_id.setText("");
            this.tf_imp_date.setText("");
            this.tf_imp_name_product.setText("");
            this.tf_imp_amount_total.setText("");
            this.tf_imp_amount_paid.setText("");
            this.tf_imp_status.setText("");
        }
        activate_edit_buttons(false);
    }
    
    private void view_table() {      
        DefaultTableModel model = (DefaultTableModel) this.tb_imports.getModel();
        model.setNumRows(0);
        int n = 1;
        for (Import p : import_list) {
            model.addRow(new Object[] {
                n++,
                p.get_id(),
                p.get_date(),
                p.get_name(),
                String.format("%,d VND", p.get_amount_total()).replace(",", "."),
                String.format("%,d VND", p.get_amount_paid()).replace(",", "."),
                p.get_status()
            });
        }
        TableUtils.adjust_table_height(tb_imports);
        
        try {
            tb_imports.setRowSelectionInterval(selected_row, selected_row);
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
        this.tf_imp_id.setEditable(checked);
        this.tf_imp_date.setEditable(checked);
        this.tf_imp_name_product.setEditable(checked);
        this.tf_imp_amount_total.setEditable(checked);
        this.tf_imp_amount_paid.setEditable(checked);
        this.tf_imp_status.setEditable(checked);
    }
    
    private void set_selected_import_data(Import i) {
        i.set_id(this.tf_imp_id.getText());
        i.set_date(this.tf_imp_date.getText());
        i.set_name(this.tf_imp_name_product.getText());
        i.set_amount_total(Integer.valueOf(this.tf_imp_amount_total.getText()));
        i.set_amount_paid(Integer.valueOf(this.tf_imp_amount_total.getText()));
        i.set_status(this.tf_imp_status.getText());
    }
    
    private Import get_selected_import() {
        String id = this.tf_imp_id.getText();
        String date = this.tf_imp_date.getText();        
        String name = this.tf_imp_name_product.getText();
        int amount_total = Integer.valueOf(this.tf_imp_amount_total.getText());
        int amount_paid = Integer.valueOf(this.tf_imp_amount_paid.getText());
        String status = this.tf_imp_status.getText();

        return new Import(id, date , name, amount_total, amount_paid, status);
    }
    
    private void tb_imports_mouse_clicked(MouseEvent event) {
        selected_row = this.tb_imports.getSelectedRow();
        view_selected_row_data();
    }
    
    private void tb_products_key_released(KeyEvent event) {
        selected_row = this.tb_imports.getSelectedRow();
        view_selected_row_data();
    }
    
    private void btn_add_clicked(ActionEvent event) {
        Import new_import = new Import();
        import_list.add(new_import);
        selected_row = import_list.size() - 1;
        view_table();
        
        this.tf_imp_id.setText("");
        this.tf_imp_date.setText("");
        this.tf_imp_name_product.setText("");
        this.tf_imp_amount_total.setText("");
        this.tf_imp_amount_paid.setText("");
        this.tf_imp_status.setText("");
        
        activate_edit_buttons(true);
    }
    
    
    private void btn_save_clicked(ActionEvent event) {
        Import new_import = get_selected_import();

        import_list.set(selected_row, new_import);
        
        view_selected_row_data();
        view_table();
        
        activate_text_field(false);
    }
    
    private void btn_cancel_clicked(ActionEvent event) {
        view_selected_row_data();
    }
    
    
   
    
    
    
    
    @SuppressWarnings("unchecked")
    private void init_components(){
        
        
        
        pn_search = new JPanel();
        pn_search.setBackground(Color.LIGHT_GRAY);
        
        lb_title = new JLabel("Nhập hàng");
        
        lb_search = new JLabel("Tìm kiếm:");
        
        lb_imp_name = new JLabel("Nhà cung cấp");
        lb_imp_date = new JLabel("Ngày nhập");
        
        lb_imp_sale = new JLabel("Tồn kho");
        lb_imp_status = new JLabel("Thanh toán cho nhà cung cấp");
        
        tf_imp_id = new JTextField();
        tf_imp_date = new JTextField();
        tf_imp_name_product = new JTextField();
        tf_imp_amount_total = new JTextField();
        tf_imp_amount_paid = new JTextField();
        tf_imp_status = new JTextField();
        
        btn_add = new JButton("Thêm mới");
        btn_add.addActionListener(this::btn_add_clicked);
        
        btn_save = new JButton("Lưu phiếu nhập");
        btn_save.addActionListener(this::btn_save_clicked);
        
        btn_cancel = new JButton("Huỷ");
        btn_cancel.addActionListener(this::btn_cancel_clicked);
        
        
        tb_imports = new JTable();
        tb_imports.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][] {
                {null, null, null, null, null, null},
            },
            new String[] {
                "Phiếu",
                "Ngày",
                "Nhà cung cấp",
                "Tổng tiền",
                "Đã thanh toán",
                "Tình trạng",
            }
        ));
        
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
        tbcm_products.getColumn(2).setPreferredWidth(5);
        tbcm_products.getColumn(3).setPreferredWidth(150);
        tbcm_products.getColumn(4).setPreferredWidth(10);
        tbcm_products.getColumn(5).setPreferredWidth(10);
        tbcm_products.getColumn(6).setPreferredWidth(5);
        
        TableUtils.set_cell_padding(
            tb_imports,
            Theme.TOP_PADDING,
            Theme.LEFT_PADDING,
            Theme.BOTTOM_PADDING,
            Theme.RIGHT_PADDING
        );
        
        sp_table_imports = new JScrollPane();
        sp_table_imports.setViewportView(tb_imports);
        
        
        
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
                    .addComponent(lb_emp_name)
                    .addComponent(tf_emp_name)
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
                    
            // Customer details
            .addGroup(gl_search.createSequentialGroup()
                .addGroup(gl_search.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addComponent(lb_emp_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_emp_name, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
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
        
        // Profit-by-employee panel
        
        GroupLayout gl_pbe = new GroupLayout(pn_profitbyemp);
        pn_profitbyemp.setLayout(gl_pbe);
        gl_pbe.setAutoCreateGaps(true);
        gl_pbe.setAutoCreateContainerGaps(true);
        
        gl_pbe.setHorizontalGroup(
            gl_pbe.createSequentialGroup()
            .addGroup(gl_pbe.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_pbe_timerange)
                .addComponent(cb_pbe_timerange)
            )
        );
        gl_pbe.setVerticalGroup(
            gl_pbe.createParallelGroup()
            .addGroup(gl_pbe.createSequentialGroup()
                .addComponent(lb_pbe_timerange)
                .addComponent(cb_pbe_timerange)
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
            .addComponent(sp_table_imports)
            .addComponent(lb_profitbyemp)
            .addComponent(pn_profitbyemp)
            .addComponent(sp_table_profitbyemp)
        );
        gl_main.setVerticalGroup(
            gl_main.createSequentialGroup()
            .addComponent(lb_title)
            .addComponent(pn_search)
            .addComponent(sp_table_employees)
            .addComponent(lb_profitbyemp)
            .addComponent(pn_profitbyemp)
            .addComponent(sp_table_profitbyemp)
        );
    }
        
        

    private JPanel pn_search;      
    private JLabel lb_title;
    private JLabel lb_search;
    private JLabel lb_imp_id;
    private JLabel lb_imp_date;
    private JLabel lb_imp_name;
    private JLabel lb_imp_sale;
    private JLabel lb_imp_status;
    private JLabel lb_imp_amount_total;
    private JLabel lb_imp_amount_paid;
    
    private JTextField tf_imp_id;
    private JTextField tf_imp_date;
    private JTextField tf_imp_name_product;
    private JTextField tf_imp_amount_total;
    private JTextField tf_imp_amount_paid;
    private JTextField tf_imp_status;
    
    private JButton btn_add;
    private JButton btn_edit;
    private JButton btn_save;
    private JButton btn_cancel;
    private JTable tb_imports;
    
    
    private JScrollPane sp_table_imports;
    
}

