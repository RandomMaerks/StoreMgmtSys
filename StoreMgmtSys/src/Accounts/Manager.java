package Accounts;

/**
 *
 * @author Admin
 */
public class Manager extends Person {
    public Manager() {
        super(3);
    }
    public Manager(String name) {
        super(3);
        this.name = name;
    }
    public Manager(String name, String phone) {
        super(3);
        this.name = name;
        this.phone = phone;
    }
}
