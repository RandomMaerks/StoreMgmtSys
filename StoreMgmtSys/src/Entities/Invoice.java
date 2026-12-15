package Entities;

import Accounts.Employee;
import Accounts.Customer;
import java.util.ArrayList;

/**
 *
 * @author Admin
 */
public class Invoice {    
    protected Customer customer = null;
    protected Employee employee = null;
    public String date = "xx/xx/xxxx";
    public String status = "Unknown";
    
    protected ArrayList<Line> lines = new ArrayList<>();
    
    // Constructor methods
    public Invoice() {}
    public Invoice(Customer customer, Employee employee, String date, String status) {
        this.customer = customer;
        this.employee = employee;
        this.date = date;
        this.status = status;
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
