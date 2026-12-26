package Entities;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ImportLine {
    private Product product = null;
    private int quantity = 0;
    private double discount = 0.0;
    private Date expiry = new Date();
    
    SimpleDateFormat date_format = new SimpleDateFormat("dd/MM/yyyy");
    
    // Constructors
    public ImportLine() {}
    public ImportLine(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
    public ImportLine(Product product, int quantity, double discount) {
        this.product = product;
        this.quantity = quantity;
        this.discount = discount;
    }
    public ImportLine(Product product, int quantity, double discount, String expiry) {
        this.product = product;
        this.quantity = quantity;
        this.discount = discount;
        set_expiry(expiry);
    }
    public ImportLine(Product product, int quantity, double discount, Date expiry) {
        this.product = product;
        this.quantity = quantity;
        this.discount = discount;
        this.expiry = expiry;
    }
    
    // Setter methods
    public void set_product(Product product) { this.product = product; }
    public void set_quantity(int quantity) { this.quantity = quantity; }
    public void set_discount(double discount) { this.discount = discount; }
    public void set_expiry(String expiry) {
        try { 
            this.expiry = date_format.parse(expiry);
        } catch (ParseException e) {
            this.expiry = new Date();
        }
    }
    public void set_expiry(Date expiry) { this.expiry = expiry; }
    
    // Getter methods
    public Product get_product() { return this.product; }
    public int get_quantity() { return this.quantity; }
    public double get_discount() { return this.discount; }
    public String get_expiry_string() {
        if (expiry == null) return "";
        return date_format.format(expiry);
    }
    public Date get_expiry() { return expiry; }
    
    public int get_total() {
        int full_price = quantity * product.get_purchase_price();
        double discount_price = full_price * (1 - discount / 100.0);
        return (int) discount_price;
    }
}