/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Accounts;

import Entities.Invoice;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author Admin
 */
public class Customer {
    private String name = "";
    private String phone = "";
    private String address = "";
    private Date birthday = new Date();
    private int debt = 0;
    
    SimpleDateFormat date_format = new SimpleDateFormat("dd/MM/yyyy");
    
    public ArrayList<Invoice> invoices = new ArrayList<>();
    
    // Constructor methods
    public Customer() {}
    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
    public Customer(String name, String phone, String address, String birthday) {
        this.name = name;
        this.phone = phone;
        this.address = address;
        set_birthday(birthday);
    }
    public Customer(String name, String phone, String address, Date birthday) {
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.birthday = birthday;
    }
    
    // Getter methods
    public String get_name() { return name; }
    public String get_phone() { return phone; }
    public String get_address() { return address; }
    public String get_birthday() { 
        if (birthday == null) return "";
        return date_format.format(birthday); 
    }
    public int get_debt() { return debt; }
    @Override public String toString() { return name; }
    
    // Setter methods
    public void set_name(String name) { this.name = name; }
    public void set_phone(String phone) { this.phone = phone; }
    public void set_address(String address) { this.address = address; }
    public void set_birthday(Date birthday) { this.birthday = birthday; }
    public void set_birthday(String birthday) {
        try { 
            this.birthday = date_format.parse(birthday);
        } catch (ParseException e) {
            this.birthday = new Date();
        }
    }
    public void set_debt(int debt) { this.debt = debt; }
    
    // Rank
    public int get_points() {
        int spending = get_total_spending();
        double points = spending / 10000;
        return (int) points;
    }
    public String get_rank() {
        int points = get_points();
        
        if (50 <= points && points < 200) return "Bạc";
        else if (200 <= points && points < 500) return "Vàng";
        else if (500 <= points) return "Kim cương";
        else return "Thành viên";
    }
    public int get_discount_percent() {
        return switch (get_rank()) {
            case "Bạc" -> 1;
            case "Vàng" -> 2;
            case "Kim cương" -> 3;
            default -> 0;
        };
    }

    // Invoices
    public int get_invoice_count() { return invoices.size(); }
    public int get_total_spending() {
        int total = 0;
        for (Invoice i : invoices) {
            total += i.get_total();
        }
        return total;
    }
}