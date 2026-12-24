package Accounts;

import Entities.Invoice;
import java.util.ArrayList;

/**
 *
 * @author Admin
 */
public class Employee {
    private String name = "";
    private String phone = "";
    private Account account = null;
    
    public ArrayList<Invoice> invoices = new ArrayList<>();
    
    // Constructors
    public Employee() {
        this.account = new Account(name, "12345678", 2);
    }
    public Employee(String name, String phone) {
        this.name = name;
        this.phone = phone;
        this.account = new Account(name, "12345678", 2);
    }
    public Employee(String name, String phone, Account account) {
        this.name = name;
        this.phone = phone;
        this.account = account;
    }
    
    // Getter methods
    public String get_name() { return this.name; }
    public String get_phone() { return this.phone; }
    public Account get_account() { return this.account; }
    @Override public String toString() { return name; }
    
    // Setter methods
    public void set_name(String name) {
        this.name = name;
        this.account.set_name(name);
    }
    public void set_phone(String phone) { this.phone = phone; }
    public void set_account(Account account) { this.account = account; }
    
    // Invoices
    public int get_invoice_count() { return invoices.size(); }
    public int get_total_profit() {
        int total = 0;
        for (Invoice i : invoices) {
            total += i.get_total();
        }
        return total;
    }
}
