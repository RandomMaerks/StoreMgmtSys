package Accounts;

import Entities.Import;
import java.util.ArrayList;

public class Vendor {
    private String name = "";
    private String contact_name = "";
    private String phone = "";
    private String address = "";
    
    public ArrayList<Import> imports = new ArrayList<>();
    
    // Constructors
    public Vendor() {}
    public Vendor(String name, String contact_name, String phone) {
        this.name = name;
        this.contact_name = contact_name;
        this.phone = phone;
    }
    public Vendor(String name, String contact_name, String phone, String address) {
        this.name = name;
        this.contact_name = contact_name;
        this.phone = phone;
        this.address = address;
    }

    // Getter methods
    public String get_name() { return name; }
    public String get_contact_name() { return contact_name; }
    public String get_phone() { return phone; }
    public String get_address() { return address; }
    @Override public String toString() { return name; }
    
    // Setter methods
    public void set_name(String name) { this.name = name; }
    public void set_contact_name(String contact_name) { this.contact_name = contact_name; }
    public void set_phone(String phone) { this.phone = phone;    }
    public void set_address(String address) { this.address = address; }
    
    // Imports
    public int get_import_count() { return imports.size(); }
    public int get_total_import() {
        int total = 0;
        for (Import i : imports) {
            total += i.get_amount_total();
        }
        return total;
    }
    public int get_total_debt() {
        int total = 0;
        for (Import i : imports) {
            total += i.get_amount_debt();
        }
        return total;
    }
}
