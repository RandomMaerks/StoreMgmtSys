package StoreMgmtSys;

import Accounts.Account;
import Accounts.AccountManager;
import Accounts.Customer;
import Accounts.Employee;
import Accounts.Vendor;
import Entities.Export;
import Entities.Import;
import Entities.Invoice;
import Entities.Product;
import Entities.Voucher;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Date;

public class Data {
    public Configuration config = new Configuration();
    
    SimpleDateFormat date_format = new SimpleDateFormat("dd/MM/yyyy");
    public Date current_date = new Date();
    
    public ArrayList<Account> account_list = new ArrayList<>();
    public ArrayList<Customer> customer_list = new ArrayList<>();
    public ArrayList<Product> product_list = new ArrayList<>();
    public ArrayList<Employee> employee_list = new ArrayList<>();
    public ArrayList<Invoice> invoice_list = new ArrayList<>();
    public ArrayList<Import> import_list = new ArrayList<>();
    public ArrayList<Export> export_list = new ArrayList<>();
    public ArrayList<Vendor> vendor_list = new ArrayList<>();
    public ArrayList<Configuration> config_list = new ArrayList<>();
    public ArrayList<Voucher> voucher_list = new ArrayList<>();
    
    public AccountManager acc_mgr = new AccountManager(this.account_list);
        
    public Data() {}
    
    public String get_date_string() {
        if (current_date == null) return "";
        return date_format.format(current_date);
    }
    public Date get_date() { return current_date; }
}