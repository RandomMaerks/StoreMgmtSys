/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Export;

import Export.Export;
import java.awt.Color;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import Addon.TableUtils;
import Addon.ReadOnlyTableModel;
import StoreMgmtSys.Data;
import ThemedContainer.CardPanel;
import ThemedContainer.ColoredButton;
import ThemedContainer.Theme;

/**
 *
 * @author Admin
 */
public class Exports extends JPanel{
    protected Data data = null;
    private static int tb_exp_selected_row = 0;
    
    public Exports(Data data) {
        this.data = data;
        init_components();
    
        activate_text_field(false);
        
        view_selected_row_data();
        view_table();
    }
    
    private void view_selected_row_data() {
        try {
            Export e = data.export_list.get(tb_exp_selected_row);

            this.tf_exp_id.setText(e.get_id());
            this.tf_exp_date.setText(e.get_date());
            this.tf_exp_type.setText(e.get_type());
            this.tf_exp_reason.setText(e.get_reason());
            this.tf_exp_name_product.setText(e.get_name_product());
            this.tf_exp_value.setText(e.get_value());

        } catch (IndexOutOfBoundsException e) {
            this.tf_exp_id.setText("");
            this.tf_exp_date.setText("");
            this.tf_exp_type.setText("");
            this.tf_exp_reason.setText("");
            this.tf_exp_name_product.setText("");
            this.tf_exp_value.setText("");
        }
        
        activate_edit_buttons(false);
    }
    
    private void view_table() {      
        DefaultTableModel model = (DefaultTableModel) this.tb_exports.getModel();
        model.setNumRows(0);
        int n = 1;
        for (Export e : data.export_list) {
            model.addRow(new Object[] {
                n++,
                e.get_id(),
                e.get_date(),
                e.get_type(),
                e.get_reason(),
                e.get_name_product(),
                e.get_value()               
            });
        }
        TableUtils.adjust_table_height(tb_exports);
        try {
            tb_exports.setRowSelectionInterval(tb_exp_selected_row, tb_exp_selected_row);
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
        this.tf_exp_id.setEditable(checked);
        this.tf_exp_date.setEditable(checked);
        this.tf_exp_type.setEditable(checked);
        this.tf_exp_reason.setEditable(checked);
        this.tf_exp_name_product.setEditable(checked);
        this.tf_exp_value.setEditable(checked);
    }
    
    private void set_selected_export_data(Export e) {
        e.set_id(this.tf_exp_id.getText());
        e.set_date(this.tf_exp_date.getText());
        e.set_type(this.tf_exp_type.getText());
        e.set_reason(this.tf_exp_reason.getText());
        e.set_name_product(this.tf_exp_name_product.getText());
        e.set_value(this.tf_exp_value.getText());
    }
    
    private void tb_exports_mouse_clicked(MouseEvent event) {
        tb_exp_selected_row = this.tb_exports.getSelectedRow();
        view_selected_row_data();
    }
    
    private void tb_exports_key_released(KeyEvent event) {
        tb_exp_selected_row = this.tb_exports.getSelectedRow();
        view_selected_row_data();
    }
   
    private void btn_add_clicked(ActionEvent event) {
        Export new_export = new Export();
        data.export_list.add(new_export);
        tb_exp_selected_row = data.customer_list.size() - 1;
        view_table();
        
        this.tf_exp_id.setText("");
        this.tf_exp_date.setText("");
        this.tf_exp_type.setText("");
        this.tf_exp_reason.setText("");
        this.tf_exp_name_product.setText("");
        this.tf_exp_value.setText("");
        
        activate_edit_buttons(true);
    }
    
    private void btn_edit_clicked(ActionEvent event) {
        activate_edit_buttons(true);
    }
    
    private void btn_save_clicked(ActionEvent event) {
        Export e = data.export_list.get(tb_exp_selected_row);
        set_selected_export_data(e);
        
        view_selected_row_data();
        view_table();
        
        activate_text_field(false);
    }
    
    private void btn_cancel_clicked(ActionEvent event) {
        view_selected_row_data();
    }

    
    
    @SuppressWarnings("unchecked")
    private void init_components() {
        /* MAIN CUSTOMER OVERVIEW PAGE */
        
        // Object initialization    
        
        pn_title = new JPanel();
        pn_title.setBackground(Color.LIGHT_GRAY);
        
        lb_title = new JLabel("Xuất hàng");
        lb_title.setFont(Theme.FNT_TITLE);
        
        lb_description = new JLabel(
            "Xuất hủy (hỏng, hết hạn, hao hụt) và trả hàng nhà cung cấp"
        );
        lb_description.setForeground(Theme.CLR_SUBTITLE);
        
         
        btn_add = new JButton("Thêm mới");
        btn_add.addActionListener(this::btn_add_clicked);
        
        tb_exports = new JTable(
            new ReadOnlyTableModel(
                new String[] {
                    "Phiếu",
                    "Thời gian",
                    "Loại",
                    "Lý do/ Nhà cung cấp",
                    "Hàng hóa",
                    "Giá trị"
                },
                0
            )
        );
        
        tb_exports.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                tb_exports_mouse_clicked(event);
            }
        });
        tb_exports.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent event) {
                tb_exports_key_released(event);
            }
        });
        
        tb_exports.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        
        DefaultTableColumnModel tbcm_products = (DefaultTableColumnModel) tb_exports.getColumnModel();
        tbcm_products.getColumn(0).setPreferredWidth(5);
        tbcm_products.getColumn(1).setPreferredWidth(5);
        tbcm_products.getColumn(2).setPreferredWidth(150);
        tbcm_products.getColumn(3).setPreferredWidth(10);
        tbcm_products.getColumn(4).setPreferredWidth(10);
        tbcm_products.getColumn(5).setPreferredWidth(10);
        
        TableUtils.set_cell_padding(tb_exports, Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT);
        
        sp_table_exports = new JScrollPane();
        sp_table_exports.setViewportView(tb_exports);
        
        pn_title = new JPanel();
        
        // Main layout setup
        
        GroupLayout gl_title_main = new GroupLayout(pn_title);
        pn_title.setLayout(gl_title_main);
        gl_title_main.setAutoCreateGaps(true);
        gl_title_main.setAutoCreateContainerGaps(true);
        
        gl_title_main.setHorizontalGroup(
            gl_title_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_title)
            .addGroup(gl_title_main.createSequentialGroup()
                .addComponent(lb_description)
                .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
                .addComponent(btn_add)
            )
            .addComponent(sp_table_exports)
        );
        gl_title_main.setVerticalGroup(
            gl_title_main.createSequentialGroup()
            .addComponent(lb_title)
            .addGroup(gl_title_main.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_description)
                .addComponent(btn_add, 30, 30, 30)
            )
            .addComponent(sp_table_exports)
        );
        
        
        // Layout create export
        
        lb_exp_create = new JLabel("Tạo phiếu xuất hàng");
        lb_exp_type = new JLabel("Loại phiếu");
        lb_exp_choose_product = new JLabel("Chọn sản phẩm");
        lb_exp_note = new JLabel("Ghi chú");
                
        tf_exp_type = new JTextField();
        tf_exp_reason = new JTextField();
        tf_exp_choose_product = new JTextField();
        tf_exp_auto = new JTextField();
        tf_exp_quantity = new JTextField();
        tf_exp_note = new JTextField();

        btn_save = new JButton("Xác nhận xuất kho");
        btn_save.addActionListener(this::btn_save_clicked);
        
        btn_cancel = new JButton("Huỷ");
        btn_cancel.addActionListener(this::btn_cancel_clicked);       
        
        cb_exp_type = new JComboBox(
            new String[] {
                "Xuất hủy",
                "Trả nhà cung cấp"
            }
        );
        
        lb_exp_reason = new JLabel("Lý do");
        cb_exp_reason = new JComboBox(
            new String[] {
                "Hàng hỏng",
                "Hết hạn sử dụng",
                "Hao hụt",
                "Khác"
            }
        );

                
        pn_create_exp = new JPanel();              
        
        GroupLayout gl_create_exp = new GroupLayout(pn_create_exp);
        pn_create_exp.setLayout(gl_create_exp);
        gl_create_exp.setAutoCreateGaps(true);
        gl_create_exp.setAutoCreateContainerGaps(true);
        
        gl_create_exp.setHorizontalGroup(
            gl_create_exp.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_exp_create)
            .addGroup(gl_create_exp.createSequentialGroup()
                .addComponent(lb_exp_type)
                .addComponent(tf_exp_type)
                .addComponent(cb_exp_type)
                
            )
            .addGroup(gl_create_exp.createSequentialGroup()
                .addComponent(lb_exp_reason)
                .addComponent(tf_exp_reason)
                .addComponent(cb_exp_reason)
            )
            .addGroup(gl_create_exp.createSequentialGroup()
                .addComponent(lb_exp_choose_product)
                .addComponent(tf_exp_choose_product)
            )
            .addGroup(gl_create_exp.createSequentialGroup()
                .addComponent(tf_exp_choose_product)
                .addComponent(tf_exp_quantity)
            )
            .addComponent(tf_exp_note)
            
        );
        gl_title_main.setVerticalGroup(
            gl_title_main.createSequentialGroup()
            .addComponent(lb_title)
            .addGroup(gl_title_main.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(lb_description)
                .addComponent(btn_add, 30, 30, 30)
            )
            .addComponent(sp_table_exports)
        );
        
       
        
    
    }
    

    
    
    
    private JPanel pn_title;
    private JPanel pn_create_exp;
    
    
    private JLabel lb_title;
    private JLabel lb_description;
    private JLabel lb_exp_create;
    private JLabel lb_exp_type;
    private JLabel lb_exp_choose_product;
    private JLabel lb_exp_reason;
    private JLabel lb_exp_note;
    
    private JTextField tf_exp_id;
    private JTextField tf_exp_date;
    private JTextField tf_exp_type;
    private JTextField tf_exp_reason;
    private JTextField tf_exp_name_product;
    private JTextField tf_exp_value;
    private JTextField tf_exp_choose_product;
    private JTextField tf_exp_auto;
    private JTextField tf_exp_quantity;
    private JTextField tf_exp_note;
    
    private JComboBox cb_exp_reason;
    private JComboBox cb_exp_choose_product;
    
    
    
    private JButton btn_add;
    private JButton btn_edit;
    private JButton btn_save;
    private JButton btn_cancel;  
    private JTable tb_exports;
    private JScrollPane sp_table_exports;
    
    // Particular customer page
    
    private JComboBox cb_exp_type;
    private JScrollPane sp_table_partcust_invoices;
    
    
     public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Export());
    }  
    
}


