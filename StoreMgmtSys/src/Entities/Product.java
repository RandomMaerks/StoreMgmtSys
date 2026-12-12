package Entities;

/**
 *
 * @author Admin
 */
public class Product {
    public String name = "Unknown";
    public String description = "No description";
    protected double price = 0.0;
    protected int quantity = 0;
    
    // Constructor methods
    public Product() {}
    public Product(String name, String description, double price, int quantity) {
        this.name = name;
        this.description = description;
        set_price(price);
        set_quantity(quantity);
    }
    public Product(String name, double price, int quantity) {
        this.name = name;
        set_price(price);
        set_quantity(quantity);
    }
    
    // Setter methods
    public final void set_price(double price) throws IllegalArgumentException {
        if (price < 0.0) {
            throw new IllegalArgumentException("Product price cannot be negative");
        }
        this.price = price;
    }
    public final void set_quantity(int quantity) throws IllegalArgumentException {
        if (quantity < 0) {
            throw new IllegalArgumentException("Product quantity cannot be negative");
        }
        this.quantity = quantity;
    }
    
    // Getter methods
    public double get_price() { return this.price; }
    public int get_quantity() { return this.quantity; }
}
