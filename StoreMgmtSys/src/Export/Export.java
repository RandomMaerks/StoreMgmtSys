/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Export;

import javax.swing.SwingUtilities;

/**
 *
 * @author Admin
 */
public class Export {
    private String id;
    private String date;
    private String type;
    private String reason;
    private String name_product;
    private String value;
    public String note;
    public int quantity;

    public Export(){
        this.id = "";
        this.date = "";
        this.type = "";
        this.reason = "";
        this.name_product = "";
        this.value = "";
        this.note = "";
        this.quantity = 0;
    }
    public Export(String id, String date, String type, String reason, String name_product, String value, String note, int quantity) {
        this.id = id;
        this.date = date;
        this.type = type;
        this.reason = reason;
        this.name_product = name_product;
        this.value = value;
    }

    public String get_id() {
        return id;
    }

    public String get_date() {
        return date;
    }

    public String get_type() {
        return type;
    }

    public String get_reason() {
        return reason;
    }

    public String get_name_product() {
        return name_product;
    }

    public String get_value() {
        return value;
    }
    
    public String get_note() {
        return note;
    }
    
    public int get_quantity() {
        return quantity;
    }

    public void set_id(String id) {
        this.id = id;
    }

    public void set_date(String date) {
        this.date = date;
    }

    public void set_type(String type) {
        this.type = type;
    }

    public void set_reason(String reason) {
        this.reason = reason;
    }

    public void set_name_product(String name_product) {
        this.name_product = name_product;
    }

    public void set_value(String value) {
        this.value = value;
    }

    public void set_note(String note) {
        this.note = note;
    }

    public void set_quantity(int quantity) {
        this.quantity = quantity;
    }
    
    
 
}



