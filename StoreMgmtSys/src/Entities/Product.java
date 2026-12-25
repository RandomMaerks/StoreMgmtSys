package Entities;

import java.util.ArrayList;

/**
 *
 * @author Admin
 */
public class Product {
    private String id = "";
    private String name = "";
    private String description = "";
    private String barcode = "";
    private int selling_price = 0;
    private int purchase_price = 0;
    private int quantity = 0;
    private String status = "";
    private String unit = "";
    private int minimum_quantity = 5;
    
    // Constructor methods
    public Product() {}
    public Product(String id, String barcode, String name, int selling_price,
        int purchase_price, int quantity, String status
    ) {
        this(id, barcode, name, "cái", selling_price, purchase_price, quantity, status);
    }
    public Product(String id, String barcode, String name, String unit,
        int selling_price, int purchase_price, int quantity, String status
    ) {
        this.id = id;
        this.name = name;
        this.barcode = barcode;
        this.unit = unit;
        set_selling_price(selling_price);
        set_purchase_price(purchase_price);
        set_quantity(quantity);
        this.status = status;
    }
    
    
    // Setter methods
    public void set_id(String id) { this.id = id; }
    public void set_name(String name) { this.name = name; }
    public void set_description(String description) { this.description = description; }
    public void set_barcode(String barcode) { this.barcode = barcode; }
    public void set_status(String status) { this.status = status; }
    public void set_selling_price(int price) throws IllegalArgumentException {
        if (price < 0.0) {
            throw new IllegalArgumentException("Product price cannot be negative");
        }
        this.selling_price = price;
    }
    public void set_purchase_price(int price) throws IllegalArgumentException {
        if (price < 0.0) {
            throw new IllegalArgumentException("Product price cannot be negative");
        }
        this.purchase_price = price;
    }
    public void set_quantity(int quantity) throws IllegalArgumentException {
        if (quantity < 0) {
            throw new IllegalArgumentException("Product quantity cannot be negative");
        }
        this.quantity = quantity;
    }
    
    // Getter methods
    public String get_id() { return id; }
    public String get_name() { return name; }
    public String get_description() { return description; }
    public String get_barcode() { return barcode; }
    public int get_purchase_price() { return purchase_price; }
    public String get_status() { return status; }
    public int get_selling_price() { return this.selling_price; }
    public int get_quantity() { return this.quantity; }
    @Override public String toString() { return name; }
    
    public boolean running_low() { return quantity <= minimum_quantity; }
    public boolean out_of_stock() { return quantity <= 0; }
    
    public static Product get_product(ArrayList<Product> list, String id) {
        for (Product p : list) {
            if (p.id.equals(id)) return p;
        }
        return null;
    }
}
