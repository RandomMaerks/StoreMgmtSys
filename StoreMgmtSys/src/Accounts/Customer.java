/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Accounts;

import Entities.Invoice;
import java.util.ArrayList;

/**
 *
 * @author Admin
 */
public class Customer {
    public String name = "";
    public String phone = "";
    public int point = 0;
    public int debts = 0;
    
    public ArrayList<Invoice> invoices = new ArrayList<>();
    
    // Constructor methods
    public Customer() {}
    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
    public Customer(String name, String phone, int point, int debts) {
        this.name = name;
        this.phone = phone;
        this.point = point;
        this.debts = debts;
    }
    
    // Getter methods
    public String get_name() { return name; }
    public String get_phone() { return phone; }
    public int get_point() { return point; }
    public int get_debts() { return debts; }
    
    // Setter methods
    public void set_name(String name) { this.name = name; }
    public void set_phone(String phone) { this.phone = phone; }
    public void set_point(int point) { this.point = point; }
    public void set_debts(int debts) { this.debts = debts; }

    // Invoices
    public void add_invoice(Invoice invoice) { this.invoices.add(invoice); }
    public Invoice get_invoice(int index) { return invoices.get(index); }
    public int get_total_spending() {
        int total = 0;
        for (Invoice i : invoices) {
            total += i.get_total();
        }
        return total;
    }
}