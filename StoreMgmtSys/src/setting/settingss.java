/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package setting;

/**
 *
 * @author Admin
 */
public class settingss {
    public String store_name;
    public String phone;
    public String address;
    public String size;
    public int warning_slowmoving;
    public int warning_nearexpiry;
    public String receiver_bank;
    public String receiver_bank_number;
    public String receiver_name;
    public String voucher;

    public settingss(){
        this.store_name = "";
        this.phone = "";
        this.address = "";
        this.size = "";
        this.warning_slowmoving = 0;
        this.warning_nearexpiry = 0;
        this.receiver_bank = "";
        this.receiver_bank_number = "";
        this.receiver_name = "";
        this.voucher="";
    }
    
    public settingss(String store_name, String phone, String address, String size, int warning_slowmoving, int warning_nearexpiry, String receiver_bank, String receiver_bank_number, String receiver_name, String voucher) {
        this.store_name = store_name;
        this.phone = phone;
        this.address = address;
        this.size = size;
        this.warning_slowmoving = warning_slowmoving;
        this.warning_nearexpiry = warning_nearexpiry;
        this.receiver_bank = receiver_bank;
        this.receiver_bank_number = receiver_bank_number;
        this.receiver_name = receiver_name;
        this.voucher = voucher;
    }

    public String get_store_name() { return store_name; }
    public String get_phone() { return phone; }
    public String get_address() { return address; }
    public String get_size() { return size; }
    public int get_warning_slowmoving() { return warning_slowmoving; }
    public int get_warning_nearexpiry() { return warning_nearexpiry; }
    public String get_receiver_bank() { return receiver_bank; }
    public String get_receiver_bank_number() { return receiver_bank_number; }
    public String get_receiver_name() { return receiver_name; }
    public String get_voucher() { return voucher; }
    
    public void set_store_name(String store_name) { this.store_name = store_name; }
    public void set_phone(String phone) { this.phone = phone; }
    public void set_address(String address) { this.address = address; }
    public void set_size(String size) { this.size = size; }
    public void set_warning_slowmoving(int warning_slowmoving) { this.warning_slowmoving = warning_slowmoving; }
    public void set_warning_nearexpiry(int warning_nearexpiry) { this.warning_nearexpiry = warning_nearexpiry; }
    public void set_receiver_bank(String receiver_bank) { this.receiver_bank = receiver_bank; }
    public void set_receiver_bank_number(String receiver_bank_number) { this.receiver_bank_number = receiver_bank_number; }
    public void set_receiver_name(String receiver_name) { this.receiver_name = receiver_name; }
    public void set_voucher(String voucher) { this.voucher = voucher; }
    
}
