/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Customer;

/**
 *
 * @author Admin
 */
public class Customer {
    public String full_name;
    public String phone;
    public String rank;
    public int number_bill;
    public int total_bill;
    public int point;
    public int debts;

    public Customer(String full_name, String phone, String rank, int number_bill, int total_bill, int point, int debts) {
        this.full_name = full_name;
        this.phone = phone;
        this.rank = rank;
        this.number_bill = number_bill;
        this.total_bill = total_bill;
        this.point = point;
        this.debts = debts;
    }

    public String get_full_name() {
        return full_name;
    }

    public String get_phone() {
        return phone;
    }

    public String get_rank() {
        return rank;
    }

    public int get_number_bill() {
        return number_bill;
    }

    public int get_total_bill() {
        return total_bill;
    }

    public int get_point() {
        return point;
    }

    public int get_debts() {
        return debts;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public void setNumber_bill(int number_bill) {
        this.number_bill = number_bill;
    }

    public void setTotal_bill(int total_bill) {
        this.total_bill = total_bill;
    }

    public void setPoint(int point) {
        this.point = point;
    }

    public void setDebts(int debts) {
        this.debts = debts;
    }
    
    
    
}
