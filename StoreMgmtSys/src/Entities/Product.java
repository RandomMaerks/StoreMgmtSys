package Entities;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author Admin
 */
public class Product {
    private String id = "";
    private String name = "";
    private String barcode = "";
    private int selling_price = 0;
    private int purchase_price = 0;
    private int quantity = 0;
    private String status = "";
    private String unit = "";
    private int minimum_quantity = 5;
    private Date expiry = new Date();
    private Date latest_sold = null;
    
    SimpleDateFormat date_format = new SimpleDateFormat("dd/MM/yyyy");
    
    // Constructor methods
    public Product() {}
    public Product(String id, String barcode, String name, String unit,
        int selling_price, int purchase_price, int quantity, String status
    ) {
        this(id, barcode, name, unit, selling_price, purchase_price, quantity, status, new Date());
    }
    public Product(String id, String barcode, String name, int selling_price,
        int purchase_price, int quantity, String status
    ) {
        this(id, barcode, name, "cái", selling_price, purchase_price, quantity, status, new Date());
    }
    public Product(String id, String barcode, String name, int selling_price,
        int purchase_price, int quantity, String status, String expiry
    ) {
        this(id, barcode, name, "cái", selling_price, purchase_price, quantity, status, expiry);
    }
    public Product(String id, String barcode, String name, String unit,
        int selling_price, int purchase_price, int quantity, String status, String expiry
    ) {
        this.id = id;
        this.name = name;
        this.barcode = barcode;
        this.unit = unit;
        set_selling_price(selling_price);
        set_purchase_price(purchase_price);
        set_quantity(quantity);
        this.status = status;
        set_expiry(expiry);
    }
    public Product(String id, String barcode, String name, String unit,
        int selling_price, int purchase_price, int quantity, String status, Date expiry
    ) {
        this.id = id;
        this.name = name;
        this.barcode = barcode;
        this.unit = unit;
        set_selling_price(selling_price);
        set_purchase_price(purchase_price);
        set_quantity(quantity);
        this.status = status;
        this.expiry = expiry;
    }
    
    
    // Setter methods
    public void set_id(String id) { this.id = id; }
    public void set_name(String name) { this.name = name; }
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
    public void set_expiry(String expiry) {
        try { 
            this.expiry = date_format.parse(expiry);
        } catch (ParseException e) {
            this.expiry = new Date();
        }
    }
    public void set_expiry(Date expiry) { this.expiry = expiry; }
    public void set_unit(String unit) { this.unit = unit; }
    public void set_latest_sold(Date latest_sold) { this.latest_sold = latest_sold; }
    public void set_latest_sold(String latest_sold) {
        try {
            this.latest_sold = date_format.parse(latest_sold);
        } catch (ParseException e) {
            this.latest_sold = null;
        }
    }
    
    // Getter methods
    public String get_id() { return id; }
    public String get_name() { return name; }
    public String get_barcode() { return barcode; }
    public int get_purchase_price() { return purchase_price; }
    public String get_status() { return status; }
    public int get_selling_price() { return this.selling_price; }
    public int get_quantity() { return this.quantity; }
    @Override public String toString() { return name; }
    public String get_expiry_string() {
        if (expiry == null) return "";
        return date_format.format(expiry);
    }
    public Date get_expiry() { return expiry; }
    public String get_unit() { return unit; }
    public String get_latest_sold_string() {
        if (latest_sold == null) return "Chưa bán";
        return date_format.format(latest_sold);
    }
    public Date get_latest_sold() { return this.latest_sold; }
    
    public boolean is_running_low() { return quantity <= minimum_quantity; }
    public boolean is_out_of_stock() { return quantity <= 0; }
    
    public boolean is_near_expiry() { return this.is_near_expiry(null, 30); }
    public boolean is_near_expiry(int prewarning) { return this.is_near_expiry(null, prewarning); }
    public boolean is_near_expiry(Date date, int prewarning) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        
        LocalDate reference_date;
        if (date == null) {
            reference_date = LocalDate.now();
        } else {
            reference_date = LocalDate.parse(sdf.format(date));
        }
        
        LocalDate product_expiry = LocalDate.parse(sdf.format(get_expiry()));
        return !product_expiry.isAfter(reference_date.plusDays(prewarning));
    }
    
    public boolean is_past_expiry() { return this.is_past_expiry(null); }
    public boolean is_past_expiry(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        
        LocalDate reference_date;
        if (date == null) {
            reference_date = LocalDate.now();
        } else {
            reference_date = LocalDate.parse(sdf.format(date));
        }
        
        LocalDate product_expiry = LocalDate.parse(sdf.format(get_expiry()));
        return !product_expiry.isAfter(reference_date);
    }
    
    public boolean is_slow_moving() { return this.is_slow_moving(null, 30); }
    public boolean is_slow_moving(int prewarning) { return this.is_slow_moving(null, prewarning); }
    public boolean is_slow_moving(Date date, int prewarning) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        
        LocalDate reference_date;
        if (date == null) {
            reference_date = LocalDate.now();
        } else {
            reference_date = LocalDate.parse(sdf.format(date));
        }
        
        Date latest_sold_date = get_latest_sold();
        if (latest_sold_date == null) { return true; }
        
        LocalDate latest_sold = LocalDate.parse(sdf.format(latest_sold_date));
        return !latest_sold.isAfter(reference_date.minusDays(prewarning));
    }
    
    public int get_total_stock() { return quantity * purchase_price; }
    
    public static Product get_product(ArrayList<Product> list, String id) {
        for (Product p : list) {
            if (p.id.equals(id)) return p;
        }
        return null;
    }
}
