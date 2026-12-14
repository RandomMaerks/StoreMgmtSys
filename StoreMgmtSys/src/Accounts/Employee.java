package Accounts;

/**
 *
 * @author Admin
 */
public class Employee extends Person {
    protected Manager manager = null;
    
    public Employee() {
        super(2);
    }
    public Employee(String name) {
        super(2);
        this.name = name;
    }
    public Employee(String name, String phone) {
        super(2);
        this.name = name;
        this.phone = phone;
    }
    
    public void set_manager(Manager manager) {
        this.manager = manager;
    }
}
