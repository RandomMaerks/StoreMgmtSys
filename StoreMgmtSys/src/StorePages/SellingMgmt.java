package StorePages;

import Accounts.Customer;
import Accounts.Employee;
import Addon.TextPrompt;
import Entities.Invoice;
import Entities.Line;
import Entities.Product;
import StoreMgmtSys.Data;
import ThemedContainer.ColoredButton;
import ThemedContainer.Theme;
import ThemedContainer.WrappableText;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Date;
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
        for (LinePanel pn : alpn_all_lines) {
            if (pn.product == product) {
                pn.add_quantity();
                return;
            }
        }
        
        LinePanel pn_partline = new LinePanel(this, product);
        
        alpn_all_lines.add(pn_partline);
        
        pn_all_lines.add(pn_partline);
        pn_all_lines.revalidate();
        pn_all_lines.repaint();
        
        btn_process.setEnabled(true);
        
        pn_partline.set_callback(() -> {
            int index = pn_all_lines.getComponentZOrder(pn_partline);
            
            if (index != -1) {
                alpn_all_lines.remove(index);
                pn_all_lines.remove(index);
                
                pn_all_lines.revalidate();
                pn_all_lines.repaint();
                
                update_line_amount_total();
            }
            
            if (alpn_all_lines.isEmpty()) {
                btn_process.setEnabled(false);
            }
        });
        
        update_line_amount_total();
    }
    
    private int get_line_amount_presale() {
        int total = 0;
        for (LinePanel pn : alpn_all_lines) { total += pn.get_total_presale() - pn.get_total_discount(); }
        return total;
    }
    
    private int get_invoice_discount() {
        try {
            int discount = Integer.parseInt(tf_discount.getText());
            return (int)(get_line_amount_presale() * (discount / 100.0));
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    private int get_rankexcl_discount() {
        if (cb_customers.getSelectedIndex() != 0) {
            Customer c = (Customer) cb_customers.getSelectedItem();
            return (int)(get_line_amount_presale() * (c.get_discount_percent() / 100.0));
        } else {
            return 0;
        }
    }
    
    private String get_rankexcl_rank() {
        if (cb_customers.getSelectedIndex() != 0) {
            Customer c = (Customer) cb_customers.getSelectedItem();
            return c.get_rank();
        } else {
            return "";
        }
    }
    
    private int get_invoice_amount_total() {
        int presale = get_line_amount_presale();
        int discount = get_invoice_discount();
        int rankexcl_discount = get_rankexcl_discount();
        int total = presale - discount - rankexcl_discount;
        
        return (total > 0) ? total : 0;
    }
    
    public void update_line_amount_total() {
        int presale = get_line_amount_presale();
        int discount = get_invoice_discount();
        int rankexcl_discount = get_rankexcl_discount();
        int total = get_invoice_amount_total();
        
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
        if (rankexcl_discount > 0) {
            lb_display_rankexcl.setText("Ưu đãi hạng " + get_rankexcl_rank());
            lb_amount_rankexcl.setText("-" + Theme.parse_currency(rankexcl_discount));
                
            lb_display_rankexcl.setVisible(true);
            lb_amount_rankexcl.setVisible(true);
        } else {
            lb_display_rankexcl.setText("");
            lb_amount_rankexcl.setText("");
                
            lb_display_rankexcl.setVisible(false);
            lb_amount_rankexcl.setVisible(false);
        }
    }
    
    private void clear_invoice() {
        alpn_all_lines.clear();
        
        pn_all_lines.removeAll();
        pn_all_lines.revalidate();
        pn_all_lines.repaint();
        
        btn_process.setEnabled(false);
        
        update_line_amount_total();
    }
    
    private void btn_delete_invoice_clicked(ActionEvent event) {
        int option = JOptionPane.showConfirmDialog(
            this,
            "Bạn có muốn xoá hoá đơn hiện tại không?",
            "Xoá hoá đơn",
            JOptionPane.YES_NO_OPTION
        );
        
        if (option == JOptionPane.YES_NO_OPTION) {
            clear_invoice();
        }
    }
    
    private void update_product_list() {
        Point old_position = sp_all_products.getViewport().getViewPosition();
        
        String search_query = tf_search.getText().toLowerCase();
        if (search_query.isEmpty()) {
            pn_all_products.removeAll();
            alpn_all_products.clear();

            for (Product p : data.product_list) {
                ProductPanel pn_partprod = new ProductPanel(this, p);
                pn_all_products.add(pn_partprod);
                alpn_all_products.add(pn_partprod);
            }

            pn_all_products.revalidate();
            pn_all_products.repaint();
        } else {
            pn_all_products.removeAll();
            alpn_all_products.clear();

            for (Product p : data.product_list) {
                String product_name = p.get_name().toLowerCase();
                String product_barcode = ((String)p.get_barcode()).toLowerCase();
                String product_id = ((String)p.get_id()).toLowerCase();
                if (
                    product_name.contains(search_query) 
                    || product_barcode.contains(search_query)
                    || product_id.contains(search_query)
                    ) {
                    ProductPanel pn_partprod = new ProductPanel(this, p);
                    pn_all_products.add(pn_partprod);
                    alpn_all_products.add(pn_partprod);
                }
            }

            pn_all_products.revalidate();
            pn_all_products.repaint();
        }
        
        SwingUtilities.invokeLater(() -> sp_all_products.getViewport().setViewPosition(old_position));
    }
    
    private void update_layout() {
        int width = pn_all_products.getSize().width;
        int max_card_width = 200;
        int columns = Math.floorDiv(width, max_card_width);
        ((GridLayout) pn_all_products.getLayout()).setColumns(columns > 2 ? columns : 2);
        
        if (getWidth() > 800) {
            pn_invoice.setPreferredSize(new Dimension(400, 0));
            
            add(lb_title, BorderLayout.NORTH);
            add(pn_product, BorderLayout.CENTER);
            add(pn_invoice, BorderLayout.EAST);
        } else {
            pn_invoice.setPreferredSize(new Dimension(0, 350));
            
            add(lb_title, BorderLayout.NORTH);
            add(pn_product, BorderLayout.CENTER);
            add(pn_invoice, BorderLayout.SOUTH);
        }
        
        pn_all_products.revalidate();
        pn_all_products.repaint();
        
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
    
    private void get_customer_rank(ActionEvent event) {
        if (cb_customers.getSelectedIndex() != 0) {
            Customer c = (Customer) cb_customers.getSelectedItem();
            
            if (c == null) return;
            
            int points = c.get_points();
            String rank = c.get_rank();
            int discount = c.get_discount_percent();
            int debt = c.get_debt();
            
            lb_cust_points.setText(
                "Hạng " + rank + 
                " — Điểm: " + points +
                (discount > 0 ? " • Ưu đãi " + discount + "%" : "") +
                (debt > 0 ? " • Đang nợ " + Theme.parse_currency(debt) : "")
            );
            lb_cust_points.setVisible(true);
        } else {
            lb_cust_points.setText("");
            lb_cust_points.setVisible(false);
        }
        
        update_line_amount_total();
    }
    
    private void btn_process_clicked(ActionEvent event) {
        if (alpn_all_lines.isEmpty()) {
            return;
        }
        
        String input = JOptionPane.showInputDialog(
            this,
            "Khách trả (để trống nếu trả đủ):",
            "Thanh toán",
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (input == null) return;
        if (input.isEmpty()) { input = "" + get_invoice_amount_total(); }
        
        int amount_paid = 0;
        try {
            amount_paid = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this,
                "Số tiền trả phải là số nguyên, đơn vị tiền tệ VND.",
                "Lỗi thanh toán",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        
        int total = get_invoice_amount_total();
        if (amount_paid < total) {
            JOptionPane.showMessageDialog(
                this,
                "Khách chưa trả đủ tiền!",
                "Lỗi thanh toán",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        } else if (amount_paid > total) {
            JOptionPane.showMessageDialog(
                this,
                "Thanh toán thành công! Tiền phải trả lại khách hàng: " + Theme.parse_currency(amount_paid - total),
                "Thành công",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Thanh toán thành công!",
                "Thành công",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
        
        ArrayList<Line> all_lines = new ArrayList<>();
        for (LinePanel pn : alpn_all_lines) {
            all_lines.add(pn.get_line());
        }
            
        Customer customer = null;
        if (cb_customers.getSelectedIndex() != 0) {
            customer = (Customer) cb_customers.getSelectedItem();
        }
            
        Employee employee = null;
        for (Employee e : data.employee_list) {
            if (data.acc_mgr.is_current_account(e.get_account())) {
                employee = e;
                break;
            }
        }
            
        Date date = new Date();
            
        String status = "Thành công";
            
        Invoice invoice = new Invoice(customer, employee, date, status, all_lines);
        invoice.update_product();
        
        data.invoice_list.add(invoice);
        
        cb_customers.setSelectedIndex(0);
            
        clear_invoice();
        update_product_list();
    }
    
    private void btn_add_customer_clicked(ActionEvent event) {
        String customer_name = JOptionPane.showInputDialog(
            this,
            "Tên khách hàng:",
            "Thêm khách hàng",
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (customer_name == null) return;
        
        String customer_phone = JOptionPane.showInputDialog(
            this,
            "Số điện thoại:",
            "Thêm khách hàng",
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (customer_phone == null) return;
        
        Customer new_customer = new Customer(customer_name, customer_phone);
        data.customer_list.add(new_customer);
        
        get_customer_names();
    }
    
    public void reset() {
        update_product_list();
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
        tf_search.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent event) { update_product_list(); }
            @Override public void removeUpdate(DocumentEvent event) { update_product_list(); }
            @Override public void changedUpdate(DocumentEvent event) { update_product_list(); }
        });
        
        pn_all_products = new ProductGrid();
        
        sp_all_products = new JScrollPane(pn_all_products);
        sp_all_products.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        
        alpn_all_products = new ArrayList<>();
               
        pn_invoice = new JPanel();
        pn_invoice.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        pn_invoice.setMinimumSize(new Dimension(400, 300));
        
        btn_delete_invoice = new JButton("Xoá đơn");
        btn_delete_invoice.addActionListener(this::btn_delete_invoice_clicked);
        
        cb_customers = new JComboBox();
        get_customer_names();
        cb_customers.addActionListener(this::get_customer_rank);
        
        btn_add_customer = new JButton("+");
        btn_add_customer.addActionListener(this::btn_add_customer_clicked);
            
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
        tf_discount.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent event) { update_line_amount_total(); }
            @Override public void removeUpdate(DocumentEvent event) { update_line_amount_total(); }
            @Override public void changedUpdate(DocumentEvent event) { update_line_amount_total(); }
        });
        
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
        btn_process.addActionListener(this::btn_process_clicked);
        btn_process.setEnabled(false);
        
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
            .addComponent(lb_cust_points)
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
            .addComponent(lb_cust_points)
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
    private JScrollPane sp_all_products;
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
        
        ta_product_name = new WrappableText(product.get_name());
        ta_product_name.setFont(Theme.FNT_SUBTITLE);
        ta_product_name.setRows(2);
        ta_product_name.setColumns(10);
        
        lb_selling_price = new JLabel(
            Theme.parse_currency(product.get_selling_price()) +
            " / " + product.get_unit()
        );
        lb_selling_price.setFont(Theme.FNT_SUBTITLE);
        lb_selling_price.setForeground(Theme.CLR_PRIMARY);
        
        lb_quantity = new JLabel();
        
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
        
        if (product.is_out_of_stock()) {
            setBackground(Color.LIGHT_GRAY);
            
            lb_quantity.setForeground(Theme.NEGATIVE);
            lb_quantity.setText("Hết hàng");
        } else if (product.is_running_low()) {
            setBackground(Color.WHITE);
            
            addMouseListener(card_listener);
            ta_product_name.addMouseListener(card_listener);
            lb_selling_price.addMouseListener(card_listener);
            lb_quantity.addMouseListener(card_listener);
            
            lb_quantity.setForeground(Theme.NEUTRAL);
            lb_quantity.setText("Tồn " + product.get_quantity());
        } else {
            setBackground(Color.WHITE);
            
            addMouseListener(card_listener);
            ta_product_name.addMouseListener(card_listener);
            lb_selling_price.addMouseListener(card_listener);
            lb_quantity.addMouseListener(card_listener);
            
            lb_quantity.setForeground(Color.GRAY);
            lb_quantity.setText("Tồn " + product.get_quantity());
        }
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
        
        return quantity * (int)(price * (discount / 100.0));
    }
    
    public int get_total() {
        int price = product.get_selling_price();
        int quantity = (int) spnr_quantity.getValue();
        double discount = 0;
        try {
            discount = Double.parseDouble(tf_discount.getText());
        } catch (Exception e) {}
        
        return quantity * (int)(price * (1 - discount / 100.0));
    }
    
    private void update_total() {
        lb_total.setText(Theme.parse_currency(get_total()));
        main.update_line_amount_total();
    }
    
    public void set_callback(Runnable callback) {
        btn_delete.addActionListener(e -> callback.run());
    }
    
    public Line get_line() {
        int quantity = (int) spnr_quantity.getValue();
        
        String discount_string = tf_discount.getText();
        double discount = 0.0;
        if (!discount_string.isEmpty()) {
            discount = Double.parseDouble(discount_string);
        }
        
        return new Line(product, quantity, discount);
    }
    
    public void add_quantity() {
        int old_quantity = (int) spnr_quantity.getValue();
        spnr_quantity.setValue(old_quantity + 1);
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
