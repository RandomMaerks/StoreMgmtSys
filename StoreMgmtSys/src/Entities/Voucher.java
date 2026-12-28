package Entities;

import ThemedContainer.Theme;

public class Voucher {
    private String name = "";
    private int amount = 0;
    private double percent = 0.0;
    private VoucherType type = null;
    
    public enum VoucherType {
        PERCENT,
        AMOUNT
    }
    
    public Voucher() {}
    public Voucher(String name, int amount) {
        this.name = name;
        this.amount = amount;
        this.type = VoucherType.AMOUNT;
    }
    
    public Voucher(String name, double percent) {
        this.name = name;
        this.percent = percent;
        this.type = VoucherType.PERCENT;
    }
    
    public void set_name(String name) { this.name = name; }
    public void set_discount(int amount) {
        this.amount = amount;
        this.type = VoucherType.AMOUNT;
    }
    public void set_discount(double percent) {
        this.percent = percent;
        this.type = VoucherType.PERCENT;
    }
    public void set_discount(String discount, VoucherType type) {
        if (type == VoucherType.PERCENT) {
            double percent = Double.parseDouble(discount);
            set_discount(percent);
            this.type = VoucherType.PERCENT;
        } else {
            int amount = Integer.parseInt(discount);
            set_discount(amount);
            this.type = VoucherType.AMOUNT;
        }
    }
    
    public String get_name() { return name; }
    public double get_discount() {
        if (type == VoucherType.PERCENT) {
            return percent;
        } else { 
            return amount;
        }
    }
    public String get_discount_string() {
        if (type == VoucherType.PERCENT) {
            return percent + "%";
        } else { 
            return Theme.parse_currency(amount);
        }
    }
    
    public int apply_discount(int amount) {
        if (type == VoucherType.PERCENT) {
            return (int) (amount * (1 - percent / 100.0));
        } else { 
            return amount - this.amount;
        }
    }
}
