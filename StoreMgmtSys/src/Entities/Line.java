package Entities;

/**
 *
 * @author Admin
 */
public class Line {
    protected Product product = null;
    protected int quantity = 0;
    protected double discount = 0.0;
    
    // Constructor methods
    public Line() {}
    public Line(Product product, int quantity) {
        this.product = product;
        set_quantity(quantity);
    }
    public Line(Product product, int quantity, double discount) {
        this.product = product;
        set_quantity(quantity);
        this.discount = discount;
    }
    
    // Setter methods
    public void set_product(Product product) { this.product = product; }
    public final void set_quantity(int quantity) throws IllegalArgumentException {
        if (quantity < 0) {
            throw new IllegalArgumentException("Product quantity in line cannot be negative");
        }
        this.quantity = quantity;
    }
    public final void set_discount(double discount) throws IllegalArgumentException {
        if (discount < 0.0 || discount > 100.0) {
            throw new IllegalArgumentException("Discount (expressed in percentage) must be between 0 and 100");
        }
        this.discount = discount;
    }
    
    // Getter methods
    public Product get_product() { return this.product; }
    public int get_quantity() { return this.quantity; }
    public double get_discount() { return this.discount; }
    
    public int get_total() {
        int full_price = quantity * product.get_selling_price();
        return (int) (full_price * (1 - discount / 100.0));
    }
    
    public int get_total_purchased() {
        int full_price = quantity * product.get_purchase_price();
        return full_price;
    }
}
