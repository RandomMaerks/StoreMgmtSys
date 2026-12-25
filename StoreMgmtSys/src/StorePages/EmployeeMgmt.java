package StorePages;

import Accounts.Employee;
import Addon.ReadOnlyTableModel;
import Addon.TableUtils;
import StoreMgmtSys.Data;
import ThemedContainer.Theme;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;

public class EmployeeMgmt extends JPanel {
    protected Data data = null;
    private static int tb_emp_selected_row = 0;
    
    public EmployeeMgmt(Data data) {
        this.data = data;
        init_components();
        
        activate_text_field(false);
        view_selected_row_data();
        view_table();
    }
    
    private void view_selected_row_data() {
        try {
            Employee e = data.employee_list.get(tb_emp_selected_row);
            
            this.tf_emp_name.setText(e.get_name());
        } catch (IndexOutOfBoundsException e) {
            this.tf_emp_name.setText("");
        }
        
        activate_edit_buttons(false);
    }
    
    private void view_table() {      
        DefaultTableModel model = (DefaultTableModel) this.tb_employees.getModel();
        model.setNumRows(0);
        int n = 1;
        for (Employee e : data.employee_list) {
            model.addRow(new Object[] {
                n++,
                e.get_name(),
                e.get_account().get_username(),
                e.get_account().get_role(),
            });
        }
        TableUtils.adjust_table_height(tb_employees);
        try {
            tb_employees.setRowSelectionInterval(tb_emp_selected_row, tb_emp_selected_row);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        
        DefaultTableModel model2 = (DefaultTableModel) this.tb_profitbyemp.getModel();
        model2.setNumRows(0);
        for (Employee e : data.employee_list) {
            model2.addRow(new Object[] {
                e.get_name(),
                e.get_invoice_count(),
                Theme.parse_currency(e.get_total_profit())
            });
        }
        TableUtils.adjust_table_height(tb_profitbyemp);
    }
    
    private void activate_edit_buttons(boolean checked) {
        activate_text_field(checked);
        
        this.btn_save.setEnabled(checked);
        this.btn_cancel.setEnabled(checked);
        
        this.btn_add.setEnabled(!checked);
        this.btn_edit.setEnabled(!checked);
    }
    
    private void activate_text_field(boolean checked) {
        this.tf_emp_name.setEditable(checked);
    }
    
    private void set_selected_employee_data(Employee e) {
        e.set_name(this.tf_emp_name.getText());
    }
    
    private void tb_employees_mouse_clicked(MouseEvent event) {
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
    }
    
    private void btn_save_clicked(ActionEvent event) {
        Employee e = data.employee_list.get(tb_emp_selected_row);
        set_selected_employee_data(e);
        
        view_selected_row_data();
        view_table();
        
        activate_text_field(false);
    }
    
    private void btn_cancel_clicked(ActionEvent event) {
        view_selected_row_data();
    }
    
    private void btn_delete_clicked(ActionEvent event) {
        String temp_name = this.tf_emp_name.getText();
        
        int option = JOptionPane.showConfirmDialog(
            this,
            "Bạn có muốn xoá nhân viên '" + temp_name + "' không?",
            "Xoá nhân viên",
            JOptionPane.YES_NO_OPTION
        );
        
        if (option == JOptionPane.YES_NO_OPTION) {
            data.employee_list.remove(tb_emp_selected_row);
            if (tb_emp_selected_row > data.employee_list.size() - 1) tb_emp_selected_row--;
            if (tb_emp_selected_row < 0) tb_emp_selected_row = 0;
            
            view_selected_row_data();
            view_table();
        }
    }
    
    private void cb_pbe_timerange_selected(ActionEvent event) {
        String timerange = (String) this.cb_pbe_timerange.getSelectedItem();
    }
    
    public void reset() {
        activate_text_field(false);
        view_table();
        view_selected_row_data();
    }
    
    private void init_components() {
        // Object initialization
        
        pn_search = new JPanel();
        pn_search.setBackground(Color.LIGHT_GRAY);
        
        lb_title = new JLabel("Nhân viên & ca làm");
        lb_title.setFont(Theme.FNT_TITLE);
        
        lb_search = new JLabel("Tìm kiếm");
        
        lb_emp_name = new JLabel("Tên nhân viên");
        tf_emp_name = new JTextField();
        
        btn_add = new JButton("Thêm mới");
        btn_add.addActionListener(this::btn_add_clicked);
        
        btn_save = new JButton("Lưu");
        btn_save.addActionListener(this::btn_save_clicked);
        
        btn_cancel = new JButton("Huỷ bỏ");
        btn_cancel.addActionListener(this::btn_cancel_clicked);
        
        btn_edit = new JButton("Sửa");
        btn_edit.addActionListener(this::btn_edit_clicked);
        
        btn_delete = new JButton("Xoá");
        btn_delete.addActionListener(this::btn_delete_clicked);
        
        tb_employees = new JTable(
            new ReadOnlyTableModel(
                new String[] {
                    "STT",
                    "Họ tên",
                    "Tài khoản",
                    "Quyền",
                    "Trạng thái"
                },
                0
            )
        );
        tb_employees.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                tb_employees_mouse_clicked(event);
            }
        });
        tb_employees.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent event) {
                tb_employees_key_released(event);
            }
        });
        tb_employees.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        
        TableUtils.set_cell_padding(tb_employees, Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT);
        
        DefaultTableColumnModel tbcm_employee = (DefaultTableColumnModel) tb_employees.getColumnModel();
        tbcm_employee.getColumn(0).setPreferredWidth(5);
        tbcm_employee.getColumn(1).setPreferredWidth(150);
        
        sp_table_employees = new JScrollPane();
        sp_table_employees.setViewportView(tb_employees);
        
        lb_profitbyemp = new JLabel("Doanh số theo nhân viên");
        lb_profitbyemp.setFont(Theme.FNT_SUBTITLE);
        
        pn_profitbyemp = new JPanel();
        pn_profitbyemp.setBackground(Color.LIGHT_GRAY);
        
        lb_pbe_timerange = new JLabel("Khoảng thời gian");
        
        cb_pbe_timerange = new JComboBox(
            new String[] {
                "Hôm nay",
                "7 ngày gần nhất",
                "Tháng này",
                "Năm nay",
                "Tất cả"
            }
        );
        cb_pbe_timerange.setSelectedIndex(1);
        cb_pbe_timerange.addActionListener(this::cb_pbe_timerange_selected);
        
        tb_profitbyemp = new JTable(
            new ReadOnlyTableModel(
                new String[] {"Nhân viên", "Số hoá đơn", "Doanh thu"},
                0
            )
        );
        tb_profitbyemp.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        
        TableUtils.set_cell_padding(tb_profitbyemp, Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT);
        
        DefaultTableColumnModel tbcm_profitbyemp = (DefaultTableColumnModel) tb_profitbyemp.getColumnModel();
        tbcm_profitbyemp.getColumn(0).setPreferredWidth(150);
        
        sp_table_profitbyemp = new JScrollPane();
        sp_table_profitbyemp.setViewportView(tb_profitbyemp);
        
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
            .addComponent(sp_table_employees)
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
    private JLabel lb_emp_name;
    private JTextField tf_emp_name;
    private JButton btn_add;
    private JButton btn_edit;
    private JButton btn_save;
    private JButton btn_cancel;
    private JButton btn_delete;
    private JTable tb_employees;
    private JScrollPane sp_table_employees;
    private JLabel lb_profitbyemp;
    private JPanel pn_profitbyemp;
    private JLabel lb_pbe_timerange;
    private JComboBox cb_pbe_timerange;
    private JTable tb_profitbyemp;
    private JScrollPane sp_table_profitbyemp;
}
