/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StoreMgmtSys;

/**
 *
 * @author Admin
 */
public class Configuration {
    public String store_name = "";
    public String phone = "";
    public String address = "";
    public int warning_slowmoving = 30;
    public int warning_nearexpiry = 30;
    public String receiver_bank = "";
    public String receiver_bank_number = "";
    public String receiver_name = "";
    
    // Constructors
    public Configuration() {}

    // Getter methods
    public String get_store_name() { return store_name; }
    public String get_phone() { return phone; }
    public String get_address() { return address; }
    public int get_warning_slowmoving() { return warning_slowmoving; }
    public int get_warning_nearexpiry() { return warning_nearexpiry; }
    public String get_receiver_bank() { return receiver_bank; }
    public String get_receiver_bank_number() { return receiver_bank_number; }
    public String get_receiver_name() { return receiver_name; }
    
    // Setter methods    
    public void set_store_name(String store_name) { this.store_name = store_name; }
    public void set_phone(String phone) { this.phone = phone; }
    public void set_address(String address) { this.address = address; }
    public void set_warning_slowmoving(int warning_slowmoving) { this.warning_slowmoving = warning_slowmoving; }
    public void set_warning_nearexpiry(int warning_nearexpiry) { this.warning_nearexpiry = warning_nearexpiry; }
    public void set_receiver_bank(String receiver_bank) { this.receiver_bank = receiver_bank; }
    public void set_receiver_bank_number(String receiver_bank_number) { this.receiver_bank_number = receiver_bank_number; }
    public void set_receiver_name(String receiver_name) { this.receiver_name = receiver_name; }
}
