package Entities;

/**
 *
 * @author Admin
 */
public class Product {
    private String id = "-";
    private String name = "Unknown";
    private String description = "No description";
    private String barcode = "-";
    private double selling_price = 0.0;
    private double purchase_price = 0.0;
    private int quantity = 0;
    private String status = "Unavailable";
    
    // Constructor methods
    public Product() {}
    public Product(
            String id,
            String barcode,
            String name,
            double selling_price, 
            double purchase_price, 
            int quantity,
            String status
    ) {
        this.id = id;
        this.name = name;
        this.barcode = barcode;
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
    public void set_selling_price(double price) throws IllegalArgumentException {
        if (price < 0.0) {
            throw new IllegalArgumentException("Product price cannot be negative");
        }
        this.selling_price = price;
    }
    public void set_purchase_price(double price) throws IllegalArgumentException {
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
    public double get_purchase_price() { return purchase_price; }
    public String get_status() { return status; }
    public double get_selling_price() { return this.selling_price; }
    public int get_quantity() { return this.quantity; }
}
