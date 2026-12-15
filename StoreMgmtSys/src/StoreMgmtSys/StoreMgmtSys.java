package StoreMgmtSys;

import Accounts.Account;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.*;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.*;

class NavigationButton extends JButton {
    private Color clr = new Color(35, 160, 93);
    public boolean is_activated = false;
    
    public NavigationButton() {
        super();
    }
    
    public NavigationButton(String text) {
        super("🟩   " + text);
        
        setBackground(clr);
        setForeground(Color.WHITE);
        setHorizontalAlignment(SwingConstants.LEFT);
        setBorderPainted(false);
        setFocusPainted(false);
        setMargin(new Insets(3, 0, 3, 0));
        setOpaque(false);
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                setOpaque(true);
            }
            @Override
            public void mouseExited(MouseEvent event) {
                if (!is_activated) setOpaque(false);
            }
        });
    }
    
    public void set_activated(boolean checked) {
        this.is_activated = checked;
        setOpaque(checked);
        revalidate();
        repaint();
    }
}

public class StoreMgmtSys extends JFrame {
    List<Account> account_list = new ArrayList<>();
    Account current_account = null;
    
    SimpleDateFormat date_format = new SimpleDateFormat("dd/MM/yyyy");
    Date current_date = new Date();
    
    public StoreMgmtSys() {
        init_components();
        
        account_list.add(new Account("admin", "admin123", "Chủ tiệm", 3));
        account_list.add(new Account("thungan", "12345678", "Nguyễn Thu Ngân", 2));
    }
    
    private void btn_login_clicked(ActionEvent event) {
        String username = this.tf_login_username.getText();
        String password = this.tf_login_password.getText();
        
        if (username.length() == 0 || password.length() == 0) {
            lb_login_warning.setText("Hãy nhập tên đăng nhập và mật khẩu.");
            lb_login_warning.setVisible(true);
            return;
        }
        
        for (Account a : account_list) {
            if (a.is_correct_credentials(username, password)) {
                current_account = a;
                
                lb_login_warning.setVisible(false);
                
                setContentPane(pn_store_main);
                revalidate();
                repaint();
                pack();
                
                set_page("OVERVIEW");
                highlight_navbtns("OVERVIEW");
                
                lb_store_accname.setText(a.get_name());
                lb_store_accrole.setText(a.get_role());
                
                setSize(new java.awt.Dimension(1280, 720));
                
                return;
            }
        }
        
        lb_login_warning.setText("Tên đăng nhập hoặc mật khẩu chưa đúng.");
        lb_login_warning.setVisible(true);
    }
    
    private void btn_store_logout_clicked(ActionEvent event) {
        int option = JOptionPane.showConfirmDialog(
            this,
            "Bạn có muốn đăng xuất không?",
            "Đăng xuất",
            JOptionPane.YES_NO_OPTION
        );
        
        if (option == JOptionPane.YES_NO_OPTION) {
            current_account = null;
            
            setContentPane(pn_login_main);
            revalidate();
            repaint();
            pack();
            
            
            setSize(new java.awt.Dimension(1280, 720));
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
        btn_store_statistics.set_activated(false);
        btn_store_employeemgmt.set_activated(false);
        btn_store_shiftmgmt.set_activated(false);
        btn_store_settings.set_activated(false);
        
        switch (page) {
            case "OVERVIEW":
                btn_store_overview.set_activated(true);
                break;
            case "SELLING":
                btn_store_sellingmgmt.set_activated(true);
                break;
            case "PRODUCT":
                btn_store_productmgmt.set_activated(true);
                break;
            case "STOCK":
                btn_store_stockmgmt.set_activated(true);
                break;
            case "IMPORT":
                btn_store_importproduct.set_activated(true);
                break;
            case "EXPORT":
                btn_store_exportproduct.set_activated(true);
                break;
            case "CUSTOMER":
                btn_store_customermgmt.set_activated(true);
                break;
            case "VENDOR":
                btn_store_vendormgmt.set_activated(true);
                break;
            case "STATISTICS":
                btn_store_statistics.set_activated(true);
                break;
            case "EMPLOYEE":
                btn_store_employeemgmt.set_activated(true);
                break;
            case "SHIFT":
                btn_store_shiftmgmt.set_activated(true);
                break;
            case "SETTINGS":
                btn_store_settings.set_activated(true);
                break;
        }
    }
    
    private void set_page(String page) {
        CardLayout cl = (CardLayout) pn_store_content.getLayout();
        cl.show(pn_store_content, page);
    }
    
    private void btn_store_overview_clicked(ActionEvent event) {
        set_page("OVERVIEW");
        highlight_navbtns("OVERVIEW");
    }
    private void btn_store_productmgmt_clicked(ActionEvent event) {
        set_page("PRODUCT");
        highlight_navbtns("PRODUCT");
    }
    public void pn_overview_btn_selling_clicked() {
        set_page("PRODUCT");
        highlight_navbtns("PRODUCT");
    }
    private void btn_store_sellingmgmt_clicked(ActionEvent event) {
        set_page("SELLING");
        highlight_navbtns("SELLING");
    }
    private void btn_store_stockmgmt_clicked(ActionEvent event) {
        set_page("STOCK");
        highlight_navbtns("STOCK");
    }
    private void btn_store_customermgmt_clicked(ActionEvent event) {
        set_page("CUSTOMER");
        highlight_navbtns("CUSTOMER");
    }
    private void btn_store_employeemgmt_clicked(ActionEvent event) {
        set_page("EMPLOYEE");
        highlight_navbtns("EMPLOYEE");
    }
    private void btn_store_statistics_clicked(ActionEvent event) {
        set_page("STATISTICS");
        highlight_navbtns("STATISTICS");
    }
    private void btn_store_settings_clicked(ActionEvent event) {
        set_page("SETTINGS");
        highlight_navbtns("SETTINGS");
    }
    private void btn_store_importproduct_clicked(ActionEvent e) {
        set_page("IMPORT");
        highlight_navbtns("IMPORT");
    }
    private void btn_store_exportproduct_clicked(ActionEvent e) {
        set_page("EXPORT");
        highlight_navbtns("EXPORT");
    }
    private void btn_store_vendormgmt_clicked(ActionEvent e) {
        set_page("VENDOR");
        highlight_navbtns("VENDOR");
    }
    private void btn_store_shiftmgmt_clicked(ActionEvent e) {
        set_page("SHIFT");
        highlight_navbtns("SHIFT");
    }
    
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new StoreMgmtSys().setVisible(true));
    }
    
    // <editor-fold defaultstate="collapsed" desc="UI component initialization">  
    private void init_components() {
        // Window settings
        
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Hệ thống bán hàng");
        setMinimumSize(new java.awt.Dimension(700, 600));
        setSize(new java.awt.Dimension(1280, 720));
        
        Color clr_primary = new Color(20, 98, 57);
        Color clr_secondary = new Color(131, 153, 58);
        
        Font fnt_title = new Font("Segoe UI", Font.BOLD, 24);
        Font fnt_subtitle = new Font("Segoe UI", Font.BOLD, 16);
        
        /* LOGIN PAGE */
        
        // Object initialization
        
        pn_login_main = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth(), h = getHeight();
                Color color1 = clr_primary;
                Color color2 = clr_secondary;
                GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };        
        setContentPane(pn_login_main);
        
        pn_login_form = new JPanel();
        pn_login_form.setBackground(Color.WHITE);
        pn_login_form.setMaximumSize(new java.awt.Dimension(400, 200));
        
        lb_login_title = new JLabel("Quản lý cửa hàng tạp hoá");
        lb_login_title.setFont(fnt_title);
        
        lb_login_subtitle = new JLabel("Đăng nhập để bán hàng và quản lý kho");
        
        lb_login_username = new JLabel("Tên đăng nhập");
        lb_login_password = new JLabel("Mật khẩu");
        
        tf_login_username = new JTextField();
        tf_login_password = new JTextField();
        
        lb_login_warning = new JLabel();
        lb_login_warning.setForeground(Color.RED);
        lb_login_warning.setVisible(false);
        
        btn_login = new JButton("Đăng nhập");
        btn_login.setBackground(clr_primary);
        btn_login.setForeground(Color.WHITE);
        btn_login.addActionListener(this::btn_login_clicked);
        
        // Login layout setup
        
        final int PREFERRED_WIDTH = 300;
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
        );
        
        // Main layout setup
        
        pn_login_main.setLayout(new GridBagLayout());
        pn_login_main.add(pn_login_form, new GridBagConstraints());
        
        
        /* STORE PAGE */
        
        // Object initialization
        
        pn_store_main = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth(), h = getHeight();
                Color color1 = clr_primary;
                Color color2 = clr_secondary;
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        
        pn_store_sidebar = new JPanel();
        pn_store_sidebar.setOpaque(false);
        
        pn_store_content = new JPanel(new CardLayout());
        
        lb_store_title = new JLabel("Tạp hoá");
        lb_store_title.setFont(fnt_title);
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
        
        btn_store_statistics = new NavigationButton("Báo cáo & thống kê");
        btn_store_statistics.addActionListener(this::btn_store_statistics_clicked);
        
        btn_store_employeemgmt = new NavigationButton("Nhân viên & ca làm");
        btn_store_employeemgmt.addActionListener(this::btn_store_employeemgmt_clicked);
        
        btn_store_shiftmgmt = new NavigationButton("Ca làm của tôi");
        btn_store_shiftmgmt.addActionListener(this::btn_store_shiftmgmt_clicked);
        
        btn_store_settings = new NavigationButton("Cài đặt");
        btn_store_settings.addActionListener(this::btn_store_settings_clicked);    
        
        lb_store_accname = new JLabel("account_name");
        lb_store_accname.setFont(fnt_subtitle);
        lb_store_accname.setForeground(Color.WHITE);
        
        lb_store_accrole = new JLabel("account_role");
        lb_store_accrole.setForeground(Color.WHITE);
        
        btn_store_logout = new JButton("Đăng xuất");
        btn_store_logout.setBackground(Color.WHITE);
        btn_store_logout.addActionListener(this::btn_store_logout_clicked);
        
        // Page initialization
        
        pn_overview = new StorePages.Overview(() -> pn_overview_btn_selling_clicked());
        pn_store_content.add(pn_overview, "OVERVIEW");
        pn_overview.set_date(date_format.format(current_date));
        
        pn_sellingmgmt = new StorePages.SellingMgmt();
        pn_store_content.add(pn_sellingmgmt, "SELLING");
        
        pn_productmgmt = new StorePages.ProductMgmt();
        pn_store_content.add(pn_productmgmt, "PRODUCT");
        
        pn_stockmgmt = new StorePages.StockMgmt();
        pn_store_content.add(pn_stockmgmt, "STOCK");
        
        pn_importproduct = new StorePages.ImportProduct();
        pn_store_content.add(pn_importproduct, "IMPORT");
        
        pn_exportproduct = new StorePages.ExportProduct();
        pn_store_content.add(pn_exportproduct, "EXPORT");
        
        pn_customermgmt = new StorePages.CustomerMgmt();
        pn_store_content.add(pn_customermgmt, "CUSTOMER");
        
        pn_vendormgmt = new StorePages.VendorMgmt();
        pn_store_content.add(pn_vendormgmt, "VENDOR");
        
        pn_statistics = new StorePages.Statistics();
        pn_store_content.add(pn_statistics, "STATISTICS");
        
        pn_employeemgmt = new StorePages.EmployeeMgmt();
        pn_store_content.add(pn_employeemgmt, "EMPLOYEE");
        
        pn_shiftmgmt = new StorePages.CurrentShiftMgmt();
        pn_store_content.add(pn_shiftmgmt, "SHIFT");
        
        pn_settings = new StorePages.Settings();
        pn_store_content.add(pn_settings, "SETTINGS");
        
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
            .addComponent(btn_store_statistics, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_store_employeemgmt, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_store_shiftmgmt, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
            .addComponent(btn_store_statistics)
            .addComponent(btn_store_employeemgmt)
            .addComponent(btn_store_shiftmgmt)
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
        
        GroupLayout gl_store = new GroupLayout(pn_store_main);
        pn_store_main.setLayout(gl_store);
        
        gl_store.setHorizontalGroup(
            gl_store.createSequentialGroup()
            .addComponent(pn_store_sidebar, 220, 220, 220)
            .addComponent(pn_store_content)
        );
        gl_store.setVerticalGroup(
            gl_store.createParallelGroup()
            .addComponent(pn_store_sidebar)
            .addComponent(pn_store_content)
        );
    }
    // </editor-fold>
    
    // <editor-fold defaultstate="collapsed" desc="Variable declaration">
    // Login page
    private JPanel pn_login_main;
    private JPanel pn_login_form;    
    private JLabel lb_login_title;
    private JLabel lb_login_subtitle;
    private JLabel lb_login_username;
    private JLabel lb_login_password;
    private JTextField tf_login_username;
    private JTextField tf_login_password;
    private JLabel lb_login_warning;
    private JButton btn_login;
    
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
    private NavigationButton btn_store_statistics;
    private NavigationButton btn_store_employeemgmt;
    private NavigationButton btn_store_shiftmgmt;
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
    private StorePages.Statistics pn_statistics;
    private StorePages.EmployeeMgmt pn_employeemgmt;
    private StorePages.CurrentShiftMgmt pn_shiftmgmt;
    private StorePages.Settings pn_settings;
    // </editor-fold>
}