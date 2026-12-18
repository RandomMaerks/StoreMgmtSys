/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Import;

import java.util.ArrayList;
import Entities.Product;
import java.util.Date;

/**
 *
 * @author Admin
 */
public class Import {
    private String id;
    private String name;
    public int amount_total;
    public int amount_paid;
    public String status; 
    public String date;
    /*private Date date;*/
    
    public ArrayList<Product> product = new ArrayList<>();
    
    public Import(){
        this.id = "";
        this.name = "";
        this.amount_total = 0;
        this.amount_paid = 0;
        this.status = "";
    }
    public Import(String id, String date, String name, int amount_total, int amount_paid, String status) {
        this.id = id;
        this.date = date;
        this.name = name;
        this.amount_total = amount_total;
        this.amount_paid = amount_paid;
        this.status = status;
    }

    public void set_id(String id) {
        this.id = id;
    }

    public void set_date(String date) {
        this.date = date;
    }

    public void set_name(String name) {
        this.name = name;
    }

    public void set_amount_total(int amount_total) {
        this.amount_total = amount_total;
    }

    public void set_amount_paid(int paid) {
        this.amount_paid = amount_paid;
    }

    public void set_status(String status) {
        if(amount_total-amount_paid == 0){
            this.status ="Đã thanh toán";
        }
        else if (amount_paid==0){
            this.status = "Nợ toàn phần";
        }
        else {
            this.status = "Nợ một phần";
        }
    }

    public String get_id() {
        return id;
    }

    public String get_date() {
        return date;
    }

    public String get_name() {
        return name;
    }

    public int get_amount_total() {
        return amount_total;
    }

    public int get_amount_paid() {
        return amount_paid;
    }

    public String get_status() {
        return status;
    }
    
    public String set_name_product() {
        String name_product = "";
        for (Product p : product){
            this.name_product = p.get_name(); 
        }
        return name_product;
    }
    
}
