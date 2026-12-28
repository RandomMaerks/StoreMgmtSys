package Accounts;

/**
 *
 * @author Admin
 */
public class Account {
    private String username = "";
    private String password = "";
    
    private String name = "Unknown";
    private int permission_level = 0;
    
    // Constructor methods
    public Account() {}
    public Account(String username, String password) {
        this.username = username;
        set_password(password);
    }
    public Account(String username, String password, int permission_level) {
        this.username = username;
        set_password(password);
        this.permission_level = permission_level;
    }
    public Account(String username, String password, String name, int permission_level) {
        this.username = username;
        set_password(password);
        this.name = name;
        this.permission_level = permission_level;
    }
    
    // Setter methods
    public void set_username(String username) { this.username = username; }
    public void set_password(String password) { this.password = password; }
    public void set_permission_level(int permission_level) { this.permission_level = permission_level; }
    public void set_name(String name) { this.name = name; }
    
    // Getter methods
    public String get_username() { return this.username; }
    public String get_password() { return this.password; } 
    public String get_name() { return this.name; }
    public int get_permission_level() { return this.permission_level; }
    
    // Permission    
    public boolean is_permitted(int target_perm) {
        return this.permission_level >= target_perm;
    }
    public boolean is_correct_credentials(String username, String password) {
        return (this.username.equals(username) && this.password.equals(password));
    }
    public String get_role() {
        return switch (this.permission_level) {
            case 1 -> "Khách hàng";
            case 2 -> "Nhân viên";
            case 3 -> "Chủ cửa hàng";
            default -> "Người xem";
        };
    }
}
