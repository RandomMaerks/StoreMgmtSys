package StoreMgmtSys;

import Accounts.Account;
import Accounts.Customer;
import Accounts.Employee;
import Entities.Invoice;
import Entities.Product;

import java.util.ArrayList;

public class Data {
    public String store_name;
    public ArrayList<Account> account_list = new ArrayList<>();
    public ArrayList<Customer> customer_list = new ArrayList<>();
    public ArrayList<Product> product_list = new ArrayList<>();
    public ArrayList<Employee> employee_list = new ArrayList<>();
    public ArrayList<Invoice> invoice_list = new ArrayList<>();
        
    public Data() {}
}