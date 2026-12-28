package Accounts;

import java.util.ArrayList;

public class AccountManager {
    private ArrayList<Account> account_list;
    private Account current_account;
    
    public AccountManager(ArrayList<Account> account_list) {
        this.account_list = account_list;
    }
    
    public boolean add_account(String username, String password, String name) throws AccountAlreadyExistException {
        for (Account existing : account_list) {
            if (existing.get_username().equalsIgnoreCase(username)) {
                throw new AccountAlreadyExistException("Tên đăng nhập đã tồn tại!");
            }
        }
        account_list.add(new Account(username, password, name, 3));
        return true;
    }

    public boolean remove_by_username(String username) {
        return account_list.removeIf(acc -> acc.get_username().equalsIgnoreCase(username));
    }

    public Account search_by_username(String username) {
        for (Account acc : account_list) {
            if (acc.get_username().equalsIgnoreCase(username)) {
                return acc;
            }
        }
        return null;
    }

    public boolean change_password(String username, String old_pass, String new_pass) throws MissingAccountException, IncorrectCredentialException {
        Account target = search_by_username(username);
        if (target == null) { throw new MissingAccountException("Không tồn tại tài khoản này."); }
        
        if (target.is_correct_credentials(username, old_pass)) {
            target.set_password(new_pass);
            return true;
        } else {
            throw new IncorrectCredentialException("Mật khẩu cũ không đúng.");
        }
    }

    public Account login(String username, String password) throws IncorrectCredentialException {
        Account acc = search_by_username(username);
        if (acc == null) { throw new IncorrectCredentialException("Không tồn tại tài khoản với tên đăng nhập này."); }
        
        if (acc.is_correct_credentials(username, password)) {
            this.current_account = acc;
            return acc;
        } else {
            throw new IncorrectCredentialException("Tên đăng nhập hoặc mật khẩu chưa đúng");
        }
    }
    
    public Account get_current_account() { return current_account; }
    public boolean is_current_account(Account acc) { return current_account == acc; }
    
    public boolean logout() {
        this.current_account = null;
        return true;
    }
    
    public static class AccountAlreadyExistException extends Exception {
        public AccountAlreadyExistException(String errorMessage) {
            super(errorMessage);
        }
    }
    public static class MissingAccountException extends Exception {
        public MissingAccountException(String errorMessage) {
            super(errorMessage);
        }
    }
    public static class IncorrectCredentialException extends Exception {
        public IncorrectCredentialException(String errorMessage) {
            super(errorMessage);
        }
    }
}