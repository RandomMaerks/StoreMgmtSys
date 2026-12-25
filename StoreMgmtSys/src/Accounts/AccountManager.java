package Accounts;

import java.util.ArrayList;

public class AccountManager {
    private ArrayList<Account> account_list;
    private Account current_account;
    
    public AccountManager(ArrayList<Account> account_list) {
        this.account_list = account_list;
    }
    
    /*
    public boolean addAccount(Account acc) {
        if (acc == null) {
            return false;
        }
        for (Account existing : accountList) {
            if (existing.get_username().equalsIgnoreCase(acc.get_username())) {
                System.out.println("Lỗi: Tên đăng nhập '" + acc.get_username() + "' đã tồn tại!");
                return false;
            }
        }
        accountList.add(acc);
        System.out.println("Đã thêm tài khoản: " + acc.get_username());
        return true;
    }
    
    public boolean updateAccount(String username, String newName, String newPhone, int newPermissionLevel) {
        for (Account acc : accountList) {
            if (acc.get_username().equalsIgnoreCase(username)) {
                acc.set_name(newName);
                acc.set_phone(newPhone);
                acc.set_permission_level(newPermissionLevel);
                return true;
            }
        }
        return false; 
    }

    public boolean removeByUsername(String username) {
        return accountList.removeIf(acc -> acc.get_username().equalsIgnoreCase(username));
    }

    public ArrayList<Account> searchByNameOrUsername(String keyword) {
        ArrayList<Account> result = new ArrayList<>();
        String key = keyword.toLowerCase();
        for (Account acc : accountList) {
            if (acc.get_name().toLowerCase().contains(key)
                    || acc.get_username().toLowerCase().contains(key)) {
                result.add(acc);
            }
        }
        return result;
    }
*/
    public boolean changePassword(String username, String oldPass, String newPass) {
        for (Account acc : account_list) {
            if (acc.is_correct_credentials(username, oldPass)) {
                try {
                    acc.set_password(newPass);
                    return true;
                } catch (IllegalArgumentException e) {
                    System.out.println("Lỗi: " + e.getMessage());
                    return false;
                }
            }
        }
        return false; 
    }

    public Account login(String username, String password) {
        for (Account acc : account_list) {
            if (acc.is_correct_credentials(username, password)) {
                this.current_account = acc;
                return acc;
            }
        }
        return null;
    }
    
    public Account get_current_account() { return current_account; }
    public boolean is_current_account(Account acc) { return current_account == acc; }
    
    public boolean logout() {
        this.current_account = null;
        return true;
    }
}