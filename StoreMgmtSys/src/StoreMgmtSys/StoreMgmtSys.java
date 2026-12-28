package StoreMgmtSys;

import ThemedContainer.Theme;
import Accounts.Account;
import Accounts.AccountManager;
import ThemedContainer.ColoredButton;
import ThemedContainer.NavigationButton;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

public class StoreMgmtSys extends JFrame {
    protected Data data = null;
    
    public StoreMgmtSys(Data data) {
        this.data = data;
        data.acc_mgr = new AccountManager(data.account_list);
        
        init_components();
    }
    
    private void btn_login_clicked(ActionEvent event) {        
        String username = this.tf_login_username.getText();
        String password = this.tf_login_password.getText();
        
        if (username.length() == 0 || password.length() == 0) {
            lb_login_warning.setText("Hãy nhập tên đăng nhập và mật khẩu.");
            lb_login_warning.setVisible(true);
            return;
        }
        
        try {
            Account acc = data.acc_mgr.login(username, password);
            activate_home_page(acc);
        } catch (AccountManager.IncorrectCredentialException e) {
            lb_login_warning.setText(e.getMessage());
            lb_login_warning.setVisible(true);
        }
    }
    
    private void btn_add_new_account(ActionEvent event) {
        lb_login_warning.setVisible(false);
        ((CardLayout) pn_login_register.getLayout()).show(pn_login_register, "REGISTER");
    }
    
    private void btn_register_clicked(ActionEvent event) {
        
        String username = this.tf_register_username.getText();
        String password = this.tf_register_password.getText();
        String name = this.tf_register_name.getText();
        
        if (username.length() == 0 || password.length() == 0) {
            lb_register_warning.setText("Hãy nhập tên đăng nhập và mật khẩu.");
            lb_register_warning.setVisible(true);
            return;
        }
        
        try {
            boolean success = data.acc_mgr.add_account(username, password, name);
            if (success) {
                ((CardLayout) pn_login_register.getLayout()).show(pn_login_register, "LOGIN");
            }
        } catch (AccountManager.AccountAlreadyExistException e) {
            lb_register_warning.setText(e.getMessage());
            lb_register_warning.setVisible(true);
        }
    }
    
    private void btn_cancel_register_clicked(ActionEvent event) {
        lb_login_warning.setVisible(false);
        lb_register_warning.setVisible(false);
        ((CardLayout) pn_login_register.getLayout()).show(pn_login_register, "LOGIN");
    }
    
    private void activate_home_page(Account acc) {
        lb_login_warning.setVisible(false);
        lb_register_warning.setVisible(false);
        
        int permission_level = acc.get_permission_level();
        if (permission_level == 3) {
            btn_store_overview.setVisible(true);
            btn_store_sellingmgmt.setVisible(true);
            btn_store_productmgmt.setVisible(true);
            btn_store_stockmgmt.setVisible(true);
            btn_store_importproduct.setVisible(true);
            btn_store_exportproduct.setVisible(true);
            btn_store_customermgmt.setVisible(true);
            btn_store_vendormgmt.setVisible(true);
            btn_store_employeemgmt.setVisible(true);
            btn_store_settings.setVisible(true);
        
            set_page("OVERVIEW");
            highlight_navbtns("OVERVIEW");
        } else if (permission_level == 2) {
            btn_store_overview.setVisible(true);
            btn_store_sellingmgmt.setVisible(true);
            
            btn_store_productmgmt.setVisible(false);
            btn_store_stockmgmt.setVisible(false);
            btn_store_importproduct.setVisible(false);
            btn_store_exportproduct.setVisible(false);
            btn_store_customermgmt.setVisible(false);
            btn_store_vendormgmt.setVisible(false);
            btn_store_employeemgmt.setVisible(false);
            btn_store_settings.setVisible(false);
            
            set_page("SELLING");
            highlight_navbtns("SELLING");
        }
        
        lb_store_accname.setText(acc.get_name());
        lb_store_accrole.setText(acc.get_role());
                
        lb_store_title.setText(data.config.get_store_name());
                
        setContentPane(pn_store_main);
        revalidate();
        repaint();
        pack();        
        
        setSize(new Dimension(1280, 720));
    }
    
    private void btn_store_logout_clicked(ActionEvent event) {
        int option = JOptionPane.showConfirmDialog(
            this,
            "Bạn có muốn đăng xuất không?",
            "Đăng xuất",
            JOptionPane.YES_NO_OPTION
        );
        
        if (option == JOptionPane.YES_NO_OPTION) {
            data.acc_mgr.logout();
            
            setContentPane(pn_login_main);
            revalidate();
            repaint();
            pack();
            
            
            setSize(new Dimension(1280, 720));
        }
    }
    
    private void highlight_navbtns(String page) {
        btn_store_overview.set_activated(false);
        btn_store_sellingmgmt.set_activated(false);
        btn_store_productmgmt.set_activated(false);
        btn_store_stockmgmt.set_activated(false);
        btn_store_importproduct.set_activated(false);
        btn_store_exportproduct.set_activated(false);
        btn_store_customermgmt.set_activated(false);
        btn_store_vendormgmt.set_activated(false);
        btn_store_employeemgmt.set_activated(false);
        btn_store_settings.set_activated(false);
        
        switch (page) {
            case "OVERVIEW":
                btn_store_overview.set_activated(true);
                pn_overview.reset();
                break;
            case "SELLING":
                btn_store_sellingmgmt.set_activated(true);
                pn_sellingmgmt.reset();
                break;
            case "PRODUCT":
                btn_store_productmgmt.set_activated(true);
                pn_productmgmt.reset();
                break;
            case "STOCK":
                btn_store_stockmgmt.set_activated(true);
                pn_stockmgmt.reset();
                break;
            case "IMPORT":
                btn_store_importproduct.set_activated(true);
                pn_importproduct.reset();
                break;
            case "EXPORT":
                btn_store_exportproduct.set_activated(true);
                pn_exportproduct.reset();
                break;
            case "CUSTOMER":
                btn_store_customermgmt.set_activated(true);
                pn_customermgmt.reset();
                break;
            case "VENDOR":
                btn_store_vendormgmt.set_activated(true);
                pn_vendormgmt.reset();
                break;
            case "EMPLOYEE":
                btn_store_employeemgmt.set_activated(true);
                pn_employeemgmt.reset();
                break;
            case "SETTINGS":
                btn_store_settings.set_activated(true);
                pn_settings.reset();
                break;
        }
    }
    
    private void set_page(String page) {
        CardLayout cl = (CardLayout) pn_store_content.getLayout();
        cl.show(pn_store_content, page);
        highlight_navbtns(page);
    }
    
    private void btn_store_overview_clicked(ActionEvent event) { set_page("OVERVIEW"); }
    private void btn_store_productmgmt_clicked(ActionEvent event) { set_page("PRODUCT"); }
    private void btn_store_sellingmgmt_clicked(ActionEvent event) { set_page("SELLING"); }
    private void btn_store_stockmgmt_clicked(ActionEvent event) { set_page("STOCK"); }
    private void btn_store_customermgmt_clicked(ActionEvent event) { set_page("CUSTOMER"); }
    private void btn_store_employeemgmt_clicked(ActionEvent event) { set_page("EMPLOYEE"); }
    private void btn_store_settings_clicked(ActionEvent event) { set_page("SETTINGS"); }
    private void btn_store_importproduct_clicked(ActionEvent event) { set_page("IMPORT"); }
    private void btn_store_exportproduct_clicked(ActionEvent event) { set_page("EXPORT"); }
    private void btn_store_vendormgmt_clicked(ActionEvent event) { set_page("VENDOR"); }
    
    private void pn_overview_btn_selling_clicked() {
        set_page("SELLING");
    }
    private void pn_stockmgmt_btn_import_clicked() {
        set_page("IMPORT");
        ((CardLayout) pn_importproduct.getLayout()).show(pn_importproduct, "RECEIPT");
    }
    private void pn_settings_btn_save_clicked() {
        lb_store_title.setText(data.config.get_store_name());
        lb_store_title.revalidate();
        lb_store_title.repaint();
    }
    
    // <editor-fold defaultstate="collapsed" desc="UI component initialization">  
    private void init_components() {
        // Window settings
        
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Hệ thống bán hàng");
        setMinimumSize(new java.awt.Dimension(700, 600));
        setSize(new java.awt.Dimension(1280, 720));
        
        /* LOGIN PAGE */
        
        // Object initialization
        
        pn_login_main = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth(), h = getHeight();
                Color color1 = Theme.CLR_PRIMARY;
                Color color2 = Theme.CLR_SECONDARY;
                GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };        
        setContentPane(pn_login_main);
        
        pn_login_register = new JPanel();
        pn_login_register.setMaximumSize(new java.awt.Dimension(400, 200));
        
        pn_login_form = new JPanel();
        pn_login_form.setBackground(Color.WHITE);
        
        lb_login_title = new JLabel("Quản lý cửa hàng tạp hoá");
        lb_login_title.setFont(Theme.FNT_TITLE);
        
        lb_login_subtitle = new JLabel("Đăng nhập để bán hàng và quản lý kho");
        
        lb_login_username = new JLabel("Tên đăng nhập");
        lb_login_password = new JLabel("Mật khẩu");
        
        tf_login_username = new JTextField();
        tf_login_password = new JPasswordField();
        
        lb_login_warning = new JLabel();
        lb_login_warning.setForeground(Color.RED);
        lb_login_warning.setVisible(false);
        
        btn_login = new ColoredButton("Đăng nhập", Theme.CLR_PRIMARY, Color.WHITE);
        btn_login.addActionListener(this::btn_login_clicked);
        
        btn_add_new_account = new ColoredButton("Tạo tài khoản mới", Color.WHITE, Theme.CLR_SECONDARY);
        btn_add_new_account.addActionListener(this::btn_add_new_account);
        
        pn_register_form = new JPanel();
        pn_register_form.setBackground(Color.WHITE);
        
        lb_register_title = new JLabel("Tạo tài khoản");
        lb_register_title.setFont(Theme.FNT_TITLE);
        
        lb_register_username = new JLabel("Tên đăng nhập");
        lb_register_password = new JLabel("Mật khẩu");
        lb_register_name = new JLabel("Họ tên của bạn");
        
        tf_register_username = new JTextField();
        tf_register_password = new JPasswordField();
        tf_register_name = new JTextField();
        
        lb_register_warning = new JLabel();
        lb_register_warning.setForeground(Color.RED);
        lb_register_warning.setVisible(false);
        
        btn_register = new ColoredButton("Tạo", Theme.CLR_PRIMARY, Color.WHITE);
        btn_register.addActionListener(this::btn_register_clicked);
        
        btn_cancel_register = new ColoredButton("Huỷ tạo", Color.WHITE, Theme.CLR_SECONDARY);
        btn_cancel_register.addActionListener(this::btn_cancel_register_clicked);
        
        // Login layout setup
        
        final int PREFERRED_WIDTH = 400;
        final int PREFERRED_HEIGHT = 30;
        
        GroupLayout gl_login = new GroupLayout(pn_login_form);
        pn_login_form.setLayout(gl_login);
        gl_login.setAutoCreateGaps(true);
        gl_login.setAutoCreateContainerGaps(true);
        
        gl_login.setHorizontalGroup(
            gl_login.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_login_title)
            .addComponent(lb_login_subtitle)
            .addComponent(lb_login_username)
            .addComponent(tf_login_username, PREFERRED_WIDTH, PREFERRED_WIDTH, PREFERRED_WIDTH)
            .addComponent(lb_login_password)
            .addComponent(tf_login_password, PREFERRED_WIDTH, PREFERRED_WIDTH, PREFERRED_WIDTH)
            .addComponent(lb_login_warning)
            .addComponent(btn_login, PREFERRED_WIDTH, PREFERRED_WIDTH, PREFERRED_WIDTH)
            .addComponent(btn_add_new_account, PREFERRED_WIDTH, PREFERRED_WIDTH, PREFERRED_WIDTH)
        );
        gl_login.setVerticalGroup(
            gl_login.createSequentialGroup()
            .addComponent(lb_login_title)
            .addComponent(lb_login_subtitle)
            .addGap(30, 30, 30)
            .addComponent(lb_login_username)
            .addComponent(tf_login_username, PREFERRED_HEIGHT, PREFERRED_HEIGHT, PREFERRED_HEIGHT)
            .addComponent(lb_login_password)
            .addComponent(tf_login_password, PREFERRED_HEIGHT, PREFERRED_HEIGHT, PREFERRED_HEIGHT)
            .addComponent(lb_login_warning)
            .addGap(30, 30, 30)
            .addComponent(btn_login, PREFERRED_HEIGHT, PREFERRED_HEIGHT, PREFERRED_HEIGHT)
            .addComponent(btn_add_new_account, PREFERRED_HEIGHT, PREFERRED_HEIGHT, PREFERRED_HEIGHT)
        );
        
        // Register layout setup
        
        GroupLayout gl_register = new GroupLayout(pn_register_form);
        pn_register_form.setLayout(gl_register);
        gl_register.setAutoCreateGaps(true);
        gl_register.setAutoCreateContainerGaps(true);
        
        gl_register.setHorizontalGroup(
            gl_register.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_register_title)
            .addComponent(lb_register_username)
            .addComponent(tf_register_username, PREFERRED_WIDTH, PREFERRED_WIDTH, PREFERRED_WIDTH)
            .addComponent(lb_register_password)
            .addComponent(tf_register_password, PREFERRED_WIDTH, PREFERRED_WIDTH, PREFERRED_WIDTH)
            .addComponent(lb_register_name)
            .addComponent(tf_register_name, PREFERRED_WIDTH, PREFERRED_WIDTH, PREFERRED_WIDTH)
            .addComponent(lb_register_warning)
            .addGroup(gl_register.createSequentialGroup()
                .addComponent(btn_register, 0, PREFERRED_WIDTH / 2, PREFERRED_WIDTH)
                .addComponent(btn_cancel_register, 0, PREFERRED_WIDTH / 2, PREFERRED_WIDTH)
            )
        );
        gl_register.setVerticalGroup(
            gl_register.createSequentialGroup()
            .addComponent(lb_register_title)
            .addGap(30, 30, 30)
            .addComponent(lb_register_username)
            .addComponent(tf_register_username, PREFERRED_HEIGHT, PREFERRED_HEIGHT, PREFERRED_HEIGHT)
            .addComponent(lb_register_password)
            .addComponent(tf_register_password, PREFERRED_HEIGHT, PREFERRED_HEIGHT, PREFERRED_HEIGHT)
            .addComponent(lb_register_name)
            .addComponent(tf_register_name, PREFERRED_HEIGHT, PREFERRED_HEIGHT, PREFERRED_HEIGHT)
            .addComponent(lb_register_warning)
            .addGap(30, 30, 30)
            .addGroup(gl_register.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(btn_register, PREFERRED_HEIGHT, PREFERRED_HEIGHT, PREFERRED_HEIGHT)
                .addComponent(btn_cancel_register, PREFERRED_HEIGHT, PREFERRED_HEIGHT, PREFERRED_HEIGHT)
            )
        );
        
        // Main layout setup
        
        pn_login_main.setLayout(new GridBagLayout());
        pn_login_main.add(pn_login_register, new GridBagConstraints());
        
        CardLayout cl_login = new CardLayout();
        pn_login_register.setLayout(cl_login);
        pn_login_register.add(pn_login_form, "LOGIN");
        pn_login_register.add(pn_register_form, "REGISTER");
        
        cl_login.show(pn_login_register, "LOGIN");
        
        
        /* STORE PAGE */
        
        // Object initialization
        
        pn_store_main = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth(), h = getHeight();
                Color color1 = Theme.CLR_PRIMARY;
                Color color2 = Theme.CLR_SECONDARY;
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        
        pn_store_sidebar = new JPanel();
        pn_store_sidebar.setOpaque(false);
        pn_store_sidebar.setPreferredSize(new Dimension(220, 0));
        
        pn_store_content = new JPanel(new CardLayout());
        
        lb_store_title = new JLabel();
        lb_store_title.setFont(Theme.FNT_TITLE);
        lb_store_title.setForeground(Color.WHITE);
        
        btn_store_overview = new NavigationButton("Tổng quan");
        btn_store_overview.addActionListener(this::btn_store_overview_clicked);
        
        btn_store_sellingmgmt = new NavigationButton("Bán hàng (POS)");
        btn_store_sellingmgmt.addActionListener(this::btn_store_sellingmgmt_clicked);
        
        btn_store_productmgmt = new NavigationButton("Hàng hoá & Danh mục");
        btn_store_productmgmt.addActionListener(this::btn_store_productmgmt_clicked);
        
        btn_store_stockmgmt = new NavigationButton("Tồn kho & cảnh báo");
        btn_store_stockmgmt.addActionListener(this::btn_store_stockmgmt_clicked);
        
        btn_store_importproduct = new NavigationButton("Nhập hàng");
        btn_store_importproduct.addActionListener(this::btn_store_importproduct_clicked);
        
        btn_store_exportproduct = new NavigationButton("Xuất hàng");
        btn_store_exportproduct.addActionListener(this::btn_store_exportproduct_clicked);
        
        btn_store_customermgmt = new NavigationButton("Khách hàng");
        btn_store_customermgmt.addActionListener(this::btn_store_customermgmt_clicked);
        
        btn_store_vendormgmt = new NavigationButton("Nhà cung cấp");
        btn_store_vendormgmt.addActionListener(this::btn_store_vendormgmt_clicked);
        
        btn_store_employeemgmt = new NavigationButton("Nhân viên & ca làm");
        btn_store_employeemgmt.addActionListener(this::btn_store_employeemgmt_clicked);
        
        btn_store_settings = new NavigationButton("Cài đặt");
        btn_store_settings.addActionListener(this::btn_store_settings_clicked);    
        
        lb_store_accname = new JLabel("account_name");
        lb_store_accname.setFont(Theme.FNT_SUBTITLE);
        lb_store_accname.setForeground(Color.WHITE);
        
        lb_store_accrole = new JLabel("account_role");
        lb_store_accrole.setForeground(Color.WHITE);
        
        btn_store_logout = new JButton("Đăng xuất");
        btn_store_logout.setBackground(Color.WHITE);
        btn_store_logout.addActionListener(this::btn_store_logout_clicked);
        
        // Page initialization
        
        pn_overview = new StorePages.Overview(this.data);
        pn_store_content.add(pn_overview, "OVERVIEW");
        pn_overview.set_callback_on_btn_selling_clicked(() -> pn_overview_btn_selling_clicked());
        
        pn_sellingmgmt = new StorePages.SellingMgmt(this.data);
        pn_store_content.add(pn_sellingmgmt, "SELLING");
        
        pn_productmgmt = new StorePages.ProductMgmt(this.data);
        pn_store_content.add(pn_productmgmt, "PRODUCT");
        
        pn_stockmgmt = new StorePages.StockMgmt(this.data);
        pn_store_content.add(pn_stockmgmt, "STOCK");
        pn_stockmgmt.set_callback_on_btn_import_clicked(() -> pn_stockmgmt_btn_import_clicked());
        
        pn_importproduct = new StorePages.ImportProduct(this.data);
        pn_store_content.add(pn_importproduct, "IMPORT");
        
        pn_exportproduct = new StorePages.ExportProduct(this.data);
        pn_store_content.add(pn_exportproduct, "EXPORT");
        
        pn_customermgmt = new StorePages.CustomerMgmt(this.data);
        pn_store_content.add(pn_customermgmt, "CUSTOMER");
        
        pn_vendormgmt = new StorePages.VendorMgmt(this.data);
        pn_store_content.add(pn_vendormgmt, "VENDOR");
        
        pn_employeemgmt = new StorePages.EmployeeMgmt(this.data);
        pn_store_content.add(pn_employeemgmt, "EMPLOYEE");
        
        pn_settings = new StorePages.Settings(this.data);
        pn_store_content.add(pn_settings, "SETTINGS");
        pn_settings.set_callback_on_btn_save_clicked(() -> pn_settings_btn_save_clicked());
        
        // Navigation buttons layout setup
        
        pn_store_navbtns = new JPanel();
        pn_store_navbtns.setOpaque(false);
        GroupLayout gl_store_navbtns = new GroupLayout(pn_store_navbtns);
        pn_store_navbtns.setLayout(gl_store_navbtns);
        
        gl_store_navbtns.setHorizontalGroup(
            gl_store_navbtns.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(btn_store_overview, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_store_sellingmgmt, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_store_productmgmt, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_store_stockmgmt, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_store_importproduct, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_store_exportproduct, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_store_customermgmt, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_store_vendormgmt, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_store_employeemgmt, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_store_settings, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        gl_store_navbtns.setVerticalGroup(
            gl_store_navbtns.createSequentialGroup()
            .addComponent(btn_store_overview)
            .addComponent(btn_store_sellingmgmt)
            .addComponent(btn_store_productmgmt)
            .addComponent(btn_store_stockmgmt)
            .addComponent(btn_store_importproduct)
            .addComponent(btn_store_exportproduct)
            .addComponent(btn_store_customermgmt)
            .addComponent(btn_store_vendormgmt)
            .addComponent(btn_store_employeemgmt)
            .addComponent(btn_store_settings)
        );
        
        // Sidebar layout setup
        
        GroupLayout gl_store_sidebar = new GroupLayout(pn_store_sidebar);
        pn_store_sidebar.setLayout(gl_store_sidebar);
        gl_store_sidebar.setAutoCreateGaps(true);
        gl_store_sidebar.setAutoCreateContainerGaps(true);
        
        gl_store_sidebar.setHorizontalGroup(
            gl_store_sidebar.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_store_title)
            .addComponent(pn_store_navbtns)
            .addComponent(lb_store_accname, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
            .addComponent(lb_store_accrole)
            .addComponent(btn_store_logout, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        gl_store_sidebar.setVerticalGroup(
            gl_store_sidebar.createSequentialGroup()
            .addComponent(lb_store_title)
            .addGap(20, 20, 20)
            .addComponent(pn_store_navbtns)
            .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
            .addComponent(lb_store_accname)
            .addComponent(lb_store_accrole)
            .addComponent(btn_store_logout)
        );        
        
        // Main store layout setup
        
        BorderLayout bl_store = new BorderLayout(0, 0);
        pn_store_main.setLayout(bl_store);
        pn_store_main.add(pn_store_sidebar, BorderLayout.WEST);
        pn_store_main.add(pn_store_content, BorderLayout.CENTER);
    }
    // </editor-fold>
    
    // <editor-fold defaultstate="collapsed" desc="Variable declaration">
    // Login page
    private JPanel pn_login_main;
    private JPanel pn_login_register;
    private JPanel pn_login_form;
    private JPanel pn_register_form;
    
    private JLabel lb_login_title;
    private JLabel lb_login_subtitle;
    private JLabel lb_login_username;
    private JLabel lb_login_password;
    private JTextField tf_login_username;
    private JTextField tf_login_password;
    private JLabel lb_login_warning;
    private JButton btn_login;
    private JButton btn_add_new_account;
    
    private JLabel lb_register_title;
    private JLabel lb_register_username;
    private JLabel lb_register_name;
    private JLabel lb_register_password;
    private JTextField tf_register_username;
    private JTextField tf_register_name;
    private JTextField tf_register_password;
    private JLabel lb_register_warning;
    private JButton btn_register;
    private JButton btn_cancel_register;
    
    // Store page
    private JPanel pn_store_main;
    private JPanel pn_store_sidebar;
    private JPanel pn_store_content;
    private JLabel lb_store_title;
    private JPanel pn_store_navbtns;
    private NavigationButton btn_store_overview;
    private NavigationButton btn_store_sellingmgmt;
    private NavigationButton btn_store_productmgmt;
    private NavigationButton btn_store_stockmgmt;
    private NavigationButton btn_store_importproduct;
    private NavigationButton btn_store_exportproduct;
    private NavigationButton btn_store_customermgmt;
    private NavigationButton btn_store_vendormgmt;
    private NavigationButton btn_store_employeemgmt;
    private NavigationButton btn_store_settings;
    private JLabel lb_store_accname;
    private JLabel lb_store_accrole;
    private JButton btn_store_logout;
    private StorePages.Overview pn_overview;
    private StorePages.SellingMgmt pn_sellingmgmt;
    private StorePages.ProductMgmt pn_productmgmt;
    private StorePages.StockMgmt pn_stockmgmt;
    private StorePages.ImportProduct pn_importproduct;
    private StorePages.ExportProduct pn_exportproduct;
    private StorePages.CustomerMgmt pn_customermgmt;
    private StorePages.VendorMgmt pn_vendormgmt;
    private StorePages.EmployeeMgmt pn_employeemgmt;
    private StorePages.Settings pn_settings;
    // </editor-fold>
}