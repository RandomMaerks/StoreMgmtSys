package Entities;

import Accounts.Employee;
import Accounts.Customer;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;

/**
 *
 * @author Admin
 */
public class Invoice {    
    private Customer customer = null;
    private Employee employee = null;
    private Date date = new Date();
    private String status = "Unknown";
    
    private ArrayList<Line> lines = new ArrayList<>();
    
    SimpleDateFormat date_format = new SimpleDateFormat("HH:mm:ss dd/MM/yyyy");
    
    // Constructor methods
    public Invoice() {}
    public Invoice(Customer customer, Employee employee, Date date, String status) {
        this.customer = customer;
        this.employee = employee;
        this.date = date;
        this.status = status;
        
        this.customer.invoices.add(this);
        this.employee.invoices.add(this);
    }
    public Invoice(Customer customer, Employee employee, String date, String status) {
        this.customer = customer;
        this.employee = employee;
        set_date(date);
        this.status = status;
        
        this.customer.invoices.add(this);
        this.employee.invoices.add(this);
    }
    public Invoice(Customer customer, Employee employee, Date date, String status, ArrayList lines) {
        this.customer = customer;
        this.employee = employee;
        this.date = date;
        this.status = status;
        this.lines = lines;
        
        this.customer.invoices.add(this);
        this.employee.invoices.add(this);
    }
    public Invoice(Customer customer, Employee employee, String date, String status, ArrayList lines) {
        this.customer = customer;
        this.employee = employee;
        set_date(date);
        this.status = status;
        this.lines = lines;
        
        this.customer.invoices.add(this);
        this.employee.invoices.add(this);
    }
    
    // Getter methods
    public Customer get_customer() { return customer; }
    public Employee get_employee() { return employee; }
    public String get_date() { return date_format.format(date); }
    public String get_status() { return status; }
    
    // Setter methods
    public void set_customer(Customer customer) { this.customer = customer; }
    public void set_employee(Employee employee) { this.employee = employee; }
    public void set_status() { this.status = status; }
    public void set_date(Date date) { this.date = date; }
    public void set_date(String date) {
        try { 
            this.date = date_format.parse(date);
        } catch (ParseException e) {
            System.getLogger(Customer.class.getName()).log(System.Logger.Level.ERROR, (String) null, e);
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
    
    public int get_total() {
        int total = 0;
        for (Line l : lines) {
            total += l.get_total();
        }
        return total;
    }
}
