package StorePages;

import Addon.TextPrompt;
import Entities.Line;
import Entities.Product;
import StoreMgmtSys.Data;
import ThemedContainer.ColoredButton;
import ThemedContainer.Theme;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.event.*;

public class SellingMgmt extends JPanel {
    protected Data data = null;
    
    public SellingMgmt(Data data) {
        this.data = data;
        init_components();
        
        update_product_list();
    }
    
    public void add_new_line(Product product) {
        LinePanel pn_partline = new LinePanel(this, product);
        
        alpn_all_lines.add(pn_partline);
        
        pn_all_lines.add(pn_partline);
        pn_all_lines.revalidate();
        pn_all_lines.repaint();
        
        pn_partline.set_callback(() -> {
            int index = pn_all_lines.getComponentZOrder(pn_partline);
            
            if (index != -1) {
                alpn_all_lines.remove(index);
                pn_all_lines.remove(index);
                
                pn_all_lines.revalidate();
                pn_all_lines.repaint();
                
                update_line_amount_total();
            }
        });
        
        update_line_amount_total();
    }
    
    private int get_line_amount_presale() {
        int total = 0;
        for (LinePanel pn : alpn_all_lines) { total += pn.get_total_presale(); }
        return total;
    }
    
    private int get_line_amount_discount() {
        int total = 0;
        for (LinePanel pn : alpn_all_lines) { total += pn.get_total_discount(); }
        return total;
    }
    
    private int get_line_amount_total() {
        int total = 0;
        for (LinePanel pn : alpn_all_lines) { total += pn.get_total(); }
        return total;
    }
    
    public void update_line_amount_total() {
        int presale = get_line_amount_presale();
        int discount = get_line_amount_discount();
        int total = get_line_amount_total();
        
        lb_amount_total.setText(Theme.parse_currency(total));
        lb_amount_temp.setText(Theme.parse_currency(presale));
        if (discount > 0) {
            lb_amount_discount.setVisible(true);
            lb_display_discount.setVisible(true);
            lb_amount_discount.setText("-" + Theme.parse_currency(discount));
        } else {
            lb_amount_discount.setVisible(false);
            lb_display_discount.setVisible(false);
            lb_amount_discount.setText(Theme.parse_currency(0));
        }
    }
    
    private void btn_delete_invoice_clicked(ActionEvent event) {
        int option = JOptionPane.showConfirmDialog(
            this,
            "Bạn có muốn xoá hoá đơn hiện tại không?",
            "Xoá hoá đơn",
            JOptionPane.YES_NO_OPTION
        );
        
        if (option == JOptionPane.YES_NO_OPTION) {
            pn_all_lines.removeAll();
            alpn_all_lines.clear();
            update_line_amount_total();
        }
    }
    
    private void update_product_list() {
        pn_all_products.removeAll();
        alpn_all_products.clear();
        
        for (Product p : data.product_list) {
            ProductPanel pn_partprod = new ProductPanel(this, p);
            pn_all_products.add(pn_partprod);
            alpn_all_products.add(pn_partprod);
        }
        
        pn_all_products.revalidate();
        pn_all_products.repaint();
    }
    
    private void update_layout() {
        if (getWidth() > 800) {
            pn_invoice.setPreferredSize(new Dimension(400, 0));
            
            add(lb_title, bl_main.NORTH);
            add(pn_product, bl_main.CENTER);
            add(pn_invoice, bl_main.EAST);
        } else {
            pn_invoice.setPreferredSize(new Dimension(0, 350));
            
            add(lb_title, bl_main.NORTH);
            add(pn_product, bl_main.CENTER);
            add(pn_invoice, bl_main.SOUTH);
        }
        
        for (JPanel pn : alpn_all_products) {
            pn.revalidate();
            pn.repaint();
        }
        
        revalidate();
        repaint();
    }
    
    private void get_customer_names() {
        cb_customers.removeAllItems();
        cb_customers.addItem("Khách lẻ (không tích điểm)");
        for (int i = 0; i < data.customer_list.size(); i++) {
            cb_customers.addItem(data.customer_list.get(i));
        }
    }
    
    private void init_components() {
        // Object initialization
        
        lb_title = new JLabel("Bán hàng (POS)");
        lb_title.setFont(Theme.FNT_TITLE);
        lb_title.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        
        pn_product = new JPanel();
        pn_product.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        
        tf_search = new JTextField();
        TextPrompt tp_search = new TextPrompt("Quét mã vạch hoặc gõ tên / mã sản phẩm", tf_search);
        
        pn_all_products = new ProductGrid();
        
        JScrollPane sp_all_products = new JScrollPane(pn_all_products);
        sp_all_products.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        
        alpn_all_products = new ArrayList<>();
               
        pn_invoice = new JPanel();
        pn_invoice.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        pn_invoice.setMinimumSize(new Dimension(400, 300));
        
        btn_delete_invoice = new JButton("Xoá đơn");
        btn_delete_invoice.addActionListener(this::btn_delete_invoice_clicked);
        
        cb_customers = new JComboBox();
        get_customer_names();
        
        btn_add_customer = new JButton("+");
        
        lb_cust_points = new JLabel("");
        lb_cust_points.setVisible(false);
        
        pn_all_lines = new JPanel();
        
        JScrollPane sp_all_lines = new JScrollPane(pn_all_lines);
        sp_all_lines.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        
        BoxLayout bl_all_lines = new BoxLayout(pn_all_lines, BoxLayout.PAGE_AXIS);
        pn_all_lines.setLayout(bl_all_lines);
        
        alpn_all_lines = new ArrayList<>();
        
        lb_discount = new JLabel("Giảm cả đơn (%)");
        tf_discount = new JTextField();
        
        lb_display_temp = new JLabel("Tính tạm");
        
        lb_amount_temp = new JLabel("0đ");
        lb_amount_temp.setFont(Theme.FNT_BOLD);
        
        lb_display_discount = new JLabel("Giảm cả đơn");
        lb_display_discount.setVisible(false);
        
        lb_amount_discount = new JLabel("-0đ");
        lb_amount_discount.setFont(Theme.FNT_BOLD);
        lb_amount_discount.setVisible(false);
        
        lb_display_rankexcl = new JLabel("Ưu đãi hạng -");
        lb_display_rankexcl.setVisible(false);
        
        lb_amount_rankexcl = new JLabel("-0đ");
        lb_amount_rankexcl.setFont(Theme.FNT_BOLD);
        lb_amount_rankexcl.setVisible(false);
        
        lb_display_total = new JLabel("Khách phải trả");
        lb_display_total.setFont(Theme.FNT_SUBTITLE);
        
        lb_amount_total = new JLabel("0đ");
        lb_amount_total.setFont(Theme.FNT_SUBTITLE);
        lb_amount_total.setForeground(Theme.CLR_PRIMARY);        
        
        btn_process = new ColoredButton("Thanh toán", Theme.CLR_PRIMARY, Color.WHITE);
        
        // Product layout setup
        
        GroupLayout gl_product = new GroupLayout(pn_product);
        pn_product.setLayout(gl_product);
        gl_product.setAutoCreateGaps(true);
        
        gl_product.setHorizontalGroup(
            gl_product.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(tf_search)
            .addComponent(sp_all_products)
        );
        gl_product.setVerticalGroup(
            gl_product.createSequentialGroup()
            .addComponent(tf_search, 30, 30, 30)
            .addComponent(sp_all_products)
        );
        
        // Invoice layout setup
        
        GroupLayout gl_invoice = new GroupLayout(pn_invoice);
        pn_invoice.setLayout(gl_invoice);
        gl_invoice.setAutoCreateGaps(true);
        
        gl_invoice.setHorizontalGroup(
            gl_invoice.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(btn_delete_invoice)
            .addGroup(gl_invoice.createSequentialGroup()
                .addComponent(cb_customers)
                .addComponent(btn_add_customer)
            )
            .addComponent(sp_all_lines)
            .addGroup(gl_invoice.createSequentialGroup()
                .addComponent(lb_discount)
                .addComponent(tf_discount)
            )
            .addGroup(gl_invoice.createSequentialGroup()
                .addGroup(gl_invoice.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(lb_display_temp)
                    .addComponent(lb_display_discount)
                    .addComponent(lb_display_rankexcl)
                    .addComponent(lb_display_total)
                )
                .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
                .addGroup(gl_invoice.createParallelGroup(GroupLayout.Alignment.TRAILING)
                    .addComponent(lb_amount_temp)
                    .addComponent(lb_amount_discount)
                    .addComponent(lb_amount_rankexcl)
                    .addComponent(lb_amount_total)
                )
            )            
            .addComponent(btn_process, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        gl_invoice.setVerticalGroup(
            gl_invoice.createSequentialGroup()
            .addComponent(btn_delete_invoice)
            .addGroup(gl_invoice.createParallelGroup()
                .addComponent(cb_customers, 30, 30, 30)
                .addComponent(btn_add_customer, 30, 30, 30)
            )
            .addComponent(sp_all_lines)
            .addGroup(gl_invoice.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(lb_discount)
                .addComponent(tf_discount, 30, 30, 30)
            )
            .addGroup(gl_invoice.createParallelGroup()
                .addComponent(lb_display_temp)
                .addComponent(lb_amount_temp)
            )
            .addGroup(gl_invoice.createParallelGroup()
                .addComponent(lb_display_discount)
                .addComponent(lb_amount_discount)
            )
            .addGroup(gl_invoice.createParallelGroup()
                .addComponent(lb_display_rankexcl)
                .addComponent(lb_amount_rankexcl)
            )
            .addGroup(gl_invoice.createParallelGroup()
                .addComponent(lb_display_total)
                .addComponent(lb_amount_total)
            )
            .addComponent(btn_process, 30, 30, 30)
        );
        
        // Main layout setup
        
        bl_main = new BorderLayout(0, 0);
        setLayout(bl_main);
        
        addComponentListener(new ComponentAdapter() {
            @Override public void componentResized(ComponentEvent event) { update_layout(); } 
        });
    }
    
    private JPanel pn_product;
    private JPanel pn_invoice;
    private JLabel lb_title;
    private JTextField tf_search;
    private JPanel pn_all_products;
    private ArrayList<ProductPanel> alpn_all_products;
    private JButton btn_delete_invoice;
    private JComboBox cb_customers;
    private JButton btn_add_customer;
    private JLabel lb_cust_points;
    private JPanel pn_all_lines;
    private ArrayList<LinePanel> alpn_all_lines;
    private JLabel lb_discount;
    private JTextField tf_discount;
    private JLabel lb_display_temp;
    private JLabel lb_display_discount;
    private JLabel lb_display_rankexcl;
    private JLabel lb_display_total;
    private JLabel lb_amount_temp;
    private JLabel lb_amount_discount;
    private JLabel lb_amount_rankexcl;
    private JLabel lb_amount_total;
    private ColoredButton btn_process;
    private BorderLayout bl_main;
}

class ProductPanel extends JPanel {
    protected SellingMgmt main = null;
    Product product = null;
    
    public JTextArea ta_product_name;
    public JLabel lb_selling_price;
    public JLabel lb_quantity;
    
    public ProductPanel(SellingMgmt main, Product product) {        
        this.main = main;
        this.product = product;
        
        setBackground(Color.WHITE);
        
        ta_product_name = new JTextArea(product.get_name());
        ta_product_name.setFont(Theme.FNT_SUBTITLE);
        ta_product_name.setWrapStyleWord(true);
        ta_product_name.setLineWrap(true);
        ta_product_name.setOpaque(false);
        ta_product_name.setEditable(false);
        ta_product_name.setFocusable(false);
        ta_product_name.setBackground(Color.WHITE);
        ta_product_name.setRows(2);
        ta_product_name.setColumns(10);
        
        lb_selling_price = new JLabel(Theme.parse_currency(product.get_selling_price()));
        lb_selling_price.setFont(Theme.FNT_SUBTITLE);
        lb_selling_price.setForeground(Theme.CLR_PRIMARY);
        
        lb_quantity = new JLabel("Tồn " + product.get_quantity());
        
        GroupLayout gl_main = new GroupLayout(this);
        setLayout(gl_main);
        gl_main.setAutoCreateGaps(true);
        gl_main.setAutoCreateContainerGaps(true);
        
        gl_main.setHorizontalGroup(
            gl_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(ta_product_name, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lb_selling_price)
            .addComponent(lb_quantity)
        );
        gl_main.setVerticalGroup(
            gl_main.createSequentialGroup()
            .addComponent(ta_product_name)
            .addGap(5, 5, 5)
            .addComponent(lb_selling_price)
            .addComponent(lb_quantity)
        );
        
        MouseAdapter card_listener = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                product_clicked();
            }

            @Override
            public void mouseEntered(MouseEvent e) {                
                setBackground(new Color(240, 240, 240));
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(Color.WHITE);
                setCursor(Cursor.getDefaultCursor());
            }
        };
        
        addMouseListener(card_listener);
        ta_product_name.addMouseListener(card_listener);
        lb_selling_price.addMouseListener(card_listener);
        lb_quantity.addMouseListener(card_listener);
    }
    
    private void product_clicked() {
        main.add_new_line(product);
    }
}

class LinePanel extends JPanel {
    protected SellingMgmt main = null;
    protected Product product = null;
    
    public JLabel lb_product_name;
    public JSpinner spnr_quantity;
    public JLabel lb_selling_price;
    public JLabel lb_total;
    public JTextField tf_discount;
    public JButton btn_delete;
    
    public LinePanel(SellingMgmt main, Product product) {
        this.main = main;
        this.product = product;
        
        setMaximumSize(new java.awt.Dimension(Short.MAX_VALUE, 50));
        setBorder(BorderFactory.createEmptyBorder(Theme.TOP, Theme.LEFT, Theme.BOTTOM, Theme.RIGHT));
        
        lb_product_name = new JLabel(product.get_name());
        lb_product_name.setFont(Theme.FNT_BOLD);
        
        spnr_quantity = new JSpinner(
            new SpinnerNumberModel(1, 1, product.get_quantity(), 1)
        );
        spnr_quantity.setPreferredSize(new java.awt.Dimension(40, 10));
        spnr_quantity.addChangeListener(new ChangeListener() {
            @Override public void stateChanged(ChangeEvent e) { update_total(); }
        });
        
        lb_selling_price = new JLabel("x " + Theme.parse_currency(product.get_selling_price()));
        lb_selling_price.setPreferredSize(new java.awt.Dimension(80, 10));
        
        tf_discount = new JTextField();
        TextPrompt tp_discount = new TextPrompt("Giảm giá (%)", tf_discount);
        
        lb_total = new JLabel(Theme.parse_currency(0));
        lb_total.setPreferredSize(new java.awt.Dimension(80, 10));
        lb_total.setHorizontalAlignment(SwingConstants.RIGHT);
        
        update_total();
        
        btn_delete = new JButton("×");
        
        DocumentListener listener = new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent event) { update_total(); }
            @Override public void removeUpdate(DocumentEvent event) { update_total(); }
            @Override public void changedUpdate(DocumentEvent event) { update_total(); }
        };
        
        tf_discount.getDocument().addDocumentListener(listener);
        
        JPanel pn_details = new JPanel();
        BoxLayout bl_details = new BoxLayout(pn_details, BoxLayout.LINE_AXIS);
        pn_details.setLayout(bl_details);
        pn_details.add(spnr_quantity);
        pn_details.add(Box.createRigidArea(new java.awt.Dimension(5, 0)));
        pn_details.add(lb_selling_price);
        pn_details.add(Box.createRigidArea(new java.awt.Dimension(5, 0)));
        pn_details.add(tf_discount);
        pn_details.add(Box.createRigidArea(new java.awt.Dimension(5, 0)));
        pn_details.add(lb_total);
        pn_details.add(Box.createRigidArea(new java.awt.Dimension(5, 0)));
        pn_details.add(btn_delete);
        
        GroupLayout gl_main = new GroupLayout(this);
        setLayout(gl_main);
        gl_main.setHorizontalGroup(
            gl_main.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lb_product_name)
            .addComponent(pn_details)
        );
        gl_main.setVerticalGroup(
            gl_main.createSequentialGroup()
            .addComponent(lb_product_name)
            .addComponent(pn_details)
        );
    }
    
    public int get_total_presale() {
        int price = product.get_selling_price();
        int quantity = (int) spnr_quantity.getValue();
        
        return quantity * price;
    }
    
    public int get_total_discount() {
        int price = product.get_selling_price();
        int quantity = (int) spnr_quantity.getValue();
        double discount = 0;
        try {
            discount = Double.parseDouble(tf_discount.getText());
        } catch (Exception e) {}
        
        return quantity * (int)(price * (discount / 100));
    }
    
    public int get_total() {
        int price = product.get_selling_price();
        int quantity = (int) spnr_quantity.getValue();
        double discount = 0;
        try {
            discount = Double.parseDouble(tf_discount.getText());
        } catch (Exception e) {}
        
        return quantity * (int)(price * (1 - discount / 100));
    }
    
    private void update_total() {
        lb_total.setText(Theme.parse_currency(get_total()));
        main.update_line_amount_total();
    }
    
    public void set_callback(Runnable callback) {
        btn_delete.addActionListener(e -> callback.run());
    }
    
    public Line get_line() {
        return new Line(
            product,
            (int) spnr_quantity.getValue(),
            Double.parseDouble(tf_discount.getText())
        );
    }
}

class ProductGrid extends JPanel implements Scrollable {
    public ProductGrid() { 
        setLayout(new GridLayout(0, 4, 5, 5));
    }

    @Override public Dimension getPreferredScrollableViewportSize() { return new Dimension(0, 400); }
    @Override public boolean getScrollableTracksViewportWidth() { return true; }
    @Override public boolean getScrollableTracksViewportHeight() { return false; }
    @Override public int getScrollableUnitIncrement(Rectangle vR, int o, int d) { return 30; }
    @Override public int getScrollableBlockIncrement(Rectangle vR, int o, int R) { return 100; }
}
