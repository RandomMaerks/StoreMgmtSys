package Entities;

public class ImportLine {
    private Product product = null;
    private int quantity = 0;
    private double discount = 0.0;
    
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
    
    // Setter methods
    public void set_product(Product product) { this.product = product; }
    public void set_quantity(int quantity) { this.quantity = quantity; }
    public void set_discount(double discount) { this.discount = discount; }
    
    // Getter methods
    public Product get_product() { return this.product; }
    public int get_quantity() { return this.quantity; }
    public double get_discount() { return this.discount; }
    
    public int get_total() {
        int full_price = quantity * product.get_purchase_price();
        double discount_price = full_price * (1 - discount / 100.0);
        return (int) discount_price;
    }
}