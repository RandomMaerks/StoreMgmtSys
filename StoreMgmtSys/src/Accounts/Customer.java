package Accounts;

/**
 *
 * @author Admin
 */
public class Customer extends Person {
    public Customer() {
        super(1);
    }
    public Customer(String name) {
        super(1);
        this.name = name;
    }
    public Customer(String name, String phone) {
        super(1);
        this.name = name;
        this.phone = phone;
    }
}
