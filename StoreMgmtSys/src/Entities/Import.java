package Entities;

import Accounts.Vendor;
import java.util.ArrayList;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Import {
    private static int import_count = 0;
    
    private String id = "";
    private Vendor vendor = null;
    private Date date = new Date();
    private int amount_paid = 0;
    private String note = "";
    
    SimpleDateFormat date_format = new SimpleDateFormat("dd/MM/yyyy");
    
    public ArrayList<ImportLine> import_lines = new ArrayList<>();
    
    // Constructors
    public Import(Date date, Vendor vendor) {
        set_id();
        this.date = date;
        this.vendor = vendor;
        
        this.vendor.imports.add(this);
    }
    public Import(String date, Vendor vendor) {
        set_id();
        set_date(date);
        this.vendor = vendor;
        
        this.vendor.imports.add(this);
    }
    public Import(Date date, Vendor vendor, ArrayList<ImportLine> import_lines) {
        set_id();
        this.date = date;
        this.vendor = vendor;
        this.import_lines = import_lines;
        
        this.vendor.imports.add(this);
    }
    public Import(String date, Vendor vendor, ArrayList<ImportLine> import_lines) {
        set_id();
        set_date(date);
        this.vendor = vendor;
        this.import_lines = import_lines;
        
        this.vendor.imports.add(this);
    }
        
    // Setter methods
    private void set_id() {
        this.id = String.format("PN%05d", (import_count++) + 1);
    }
    public void set_date(Date date) { this.date = date; }
    public void set_vendor(Vendor vendor) { this.vendor = vendor; }
    public void set_date(String date) {
        try { 
            this.date = date_format.parse(date);
        } catch (ParseException e) {
            this.date = new Date();
        }
    }
    public void set_amount_paid(int paid) { this.amount_paid = paid; }
    public void set_note(String note) { this.note = note; }
    
    // Getter methods
    public String get_id() { return id; }
    public String get_date_string() { 
        if (date == null) return "";
        return date_format.format(date);
    }
    public Date get_date() { return date; }
    public Vendor get_vendor() { return vendor; }
    public int get_amount_paid() { return amount_paid; }
    public String get_status() {
        int debt = get_amount_debt();
        int total = get_amount_total();
        if (debt == 0) {
            return "Đã thanh toán";
        } else if (debt == total) {
            return "Nợ toàn phần";
        } else if (debt > total) {
            return "Thừa tiền";
        } else {
            return "Nợ một phần";
        }
    }
    public int get_amount_debt() { return get_amount_total() - amount_paid; }
    public String get_note() { return this.note; }
    
    // Import lines
    public int get_line_count() { return import_lines.size(); }
    public int get_amount_total() {
        int total = 0;
        for (ImportLine l : import_lines) {
            total += l.get_total();
        }
        return total;
    }
    public void update_product() {
        for (ImportLine l : import_lines) {
            Product p = l.get_product();
            p.set_quantity(p.get_quantity() + l.get_quantity());
            p.set_expiry(l.get_expiry());
        }
    }
}
