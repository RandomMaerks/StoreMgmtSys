package Entities;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Export {
    private static int export_count = 0;
    
    private String id = "";
    private Date date = new Date();
    private String type = "";
    private String reason = "";
    private Product product = null;
    public int quantity = 0;
    public String note;
    
    SimpleDateFormat date_format = new SimpleDateFormat("HH:mm:ss dd/MM/yyyy");
    
    // Constructors
    public Export(String date, String type, String reason, Product product, int quantity) {
        set_id();
        set_date(date);
        this.type = type;
        this.reason = reason;
        this.product = product;
        this.quantity = quantity;
    }
    public Export(Date date, String type, String reason, Product product, int quantity) {
        set_id();
        this.date = date;
        this.type = type;
        this.reason = reason;
        this.product = product;
        this.quantity = quantity;
    }
    
    // Setter methods
    private void set_id() {
        this.id = String.format("PX%05d", (export_count++) + 1);
    }
    public void set_date(Date date) { this.date = date; }
    public void set_date(String date) {
        try { 
            this.date = date_format.parse(date);
        } catch (ParseException e) {
            this.date = new Date();
        }
    }
    public void set_type(String type) { this.type = type; }
    public void set_reason(String reason) { this.reason = reason; }
    public void set_product(Product product) { this.product = product; }
    public void set_quantity(int quantity) { this.quantity = quantity; }
    public void set_note(String note) { this.note = note; }
    
    // Getter methods
    public String get_id() { return id; }
    public String get_date_string() { 
        if (date == null) return "";
        return date_format.format(date);
    }
    public Date get_date() { return date; }
    public String get_type() { return type; }
    public String get_reason() { return reason; }
    public Product get_product() { return product; }
    public int get_quantity() { return quantity; }
    public String get_note() { return this.note; }
    
    // Import lines
    public int get_total() {
        return product.get_purchase_price() * quantity;
    }
    public void update_product() {
        int old_quantity = product.get_quantity();
        int new_quantity = old_quantity - quantity;
        product.set_quantity((new_quantity >= 0) ? new_quantity : 0);
    }
}