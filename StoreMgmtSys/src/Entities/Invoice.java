package Entities;

import Accounts.Employee;
import Accounts.Customer;
import ThemedContainer.Theme;
import java.text.ParseException;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

/**
 *
 * @author Admin
 */
public class Invoice {    
    private Customer customer = null;
    private Employee employee = null;
    private Date date = new Date();
    private String status = "Unknown";
    private double discount = 0;
    
    private ArrayList<Line> lines = new ArrayList<>();
    
    SimpleDateFormat date_format = new SimpleDateFormat("HH:mm:ss dd/MM/yyyy");
    
    // Constructor methods
    public Invoice(Customer customer, Employee employee, Date date, String status) {
        this.customer = customer;
        this.employee = employee;
        this.date = date;
        this.status = status;
        
        add_to_history();
    }
    public Invoice(Customer customer, Employee employee, String date, String status) {
        this.customer = customer;
        this.employee = employee;
        set_date(date);
        this.status = status;
        
        add_to_history();
    }
    public Invoice(Customer customer, Employee employee, Date date, String status, ArrayList lines) {
        this.customer = customer;
        this.employee = employee;
        this.date = date;
        this.status = status;
        this.lines = lines;
        
        add_to_history();
    }
    public Invoice(Customer customer, Employee employee, String date, String status, ArrayList lines) {
        this.customer = customer;
        this.employee = employee;
        set_date(date);
        this.status = status;
        this.lines = lines;
        
        add_to_history();
    }
    
    // Getter methods
    public Customer get_customer() { return customer; }
    public Employee get_employee() { return employee; }
    public String get_date_string() {
        if (date == null) return "";
        return date_format.format(date); 
    }
    public Date get_date() { return date; }
    public String get_status() { return status; }
    public double get_discount() { return discount; }
    public String get_product_list() {
        ArrayList<String> product_list = new ArrayList<>();
        for (int i = 0; i < lines.size(); i++) {
            Line l = lines.get(i);
            String name = l.product.get_name();
            String quantity = String.valueOf(l.quantity);
            String price = Theme.parse_currency(l.product.get_purchase_price());
            
            product_list.add(name + " (" + quantity + " × " + price + ")");
        }
        return String.join("\n", product_list);
    }
    
    // Setter methods
    public void set_customer(Customer customer) { this.customer = customer; }
    public void set_employee(Employee employee) { this.employee = employee; }
    public void set_status(String status) { this.status = status; }
    public void set_discount(double discount) { this.discount = discount; }
    public void set_date(Date date) { this.date = date; }
    public void set_date(String date) {
        try { 
            this.date = date_format.parse(date);
        } catch (ParseException e) {
            this.date = new Date();
        }
    }  
    
    // Line-related methods
    public void add_line(Product product, int quantity) {
        lines.add(new Line(product, quantity));
    }
    public void add_line(Product product, int quantity, double discount) {
        lines.add(new Line(product, quantity, discount));
    }
    public Line get_line(int index) { return lines.get(index); }
    public void set_line(int index, Product product, int quantity) {
        lines.set(index, new Line(product, quantity));
    }
    public void set_line(int index, Product product, int quantity, double discount) {
        lines.set(index, new Line(product, quantity, discount));
    }
    public void remove_line(int index) {
        lines.remove(index);
    }
    public int get_line_count() { return lines.size(); }
    
    public int get_total_purchased() {
        int total = 0;
        for (Line l : lines) {
            total += l.get_total_purchased();
        }
        return total;
    }
    
    public int get_total_presale() {
        int total = 0;
        for (Line l : lines) {
            total += l.get_total();
        }
        return total;
    }
    
    public int get_total_discount() {
        return (int)(get_total_presale() * (discount / 100.0));
    }
    
    public int get_total() {
        return (int)(get_total_presale() * (1 - discount / 100.0));
    }
    
    public int get_total_grossprofit() {
        return get_total() - get_total_purchased();
    }
    
    private void add_to_history() {
        if (this.employee != null) { this.employee.invoices.add(this); }
        if (this.customer != null) { this.customer.invoices.add(this); }
    }
    
    public void update_product() {
        for (Line l : lines) {
            Product p = l.get_product();
            int old_quantity = p.get_quantity();
            int new_quantity = old_quantity - l.get_quantity();
            p.set_quantity((new_quantity >= 0) ? new_quantity : 0);
            p.set_latest_sold(get_date());
        }
    }
}
