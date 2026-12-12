package Accounts;

/**
 *
 * @author Admin
 */
public abstract class Person {
    public String name = "Unknown";
    public String phone = "xxxxxxxxxx";
    protected int permission_level = 0;
    
    // Constructor methods
    public Person() {}
    public Person(int permission_level) {
        this.permission_level = permission_level;
    }
    
    // Permission    
    public boolean is_permitted(int target_perm) {
        return this.permission_level >= target_perm;
    }
    public String get_role() {
        return switch (this.permission_level) {
            case 1 -> "Customer";
            case 2 -> "Employee";
            case 3 -> "Manager";
            default -> "Visitor";
        };
    }
}
