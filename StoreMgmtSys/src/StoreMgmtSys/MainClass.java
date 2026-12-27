package StoreMgmtSys;

import Accounts.Account;
import Accounts.Customer;
import Accounts.Employee;
import Accounts.Vendor;
import Entities.Import;
import Entities.ImportLine;
import Entities.Invoice;
import Entities.Line;
import Entities.Product;
import java.util.ArrayList;
import java.util.Arrays;

public class MainClass {
    static Data d = new Data();
    
    public static void main(String[] args) {
        setup_data();
        
        StoreMgmtSys app = new StoreMgmtSys(d);
        app.setVisible(true);
    }
    
    private static void setup_data() {
        d.config = new Configuration();
        d.config.set_store_name("Tạp hoá");
        d.config.set_warning_nearexpiry(30);
        d.config.set_warning_slowmoving(30);
        
        d.account_list.add(new Account("admin", "admin123", "Chủ tiệm", 3));
        d.account_list.add(new Account("thungan", "12345678", "Nguyễn Thu Ngân", 2));
        d.account_list.add(new Account("minhlan", "12345678", "Trần Minh Lan", 2));
        
        d.customer_list.add(new Customer("Trần Văn Thọ", "0917552949"));
        d.customer_list.add(new Customer("Nguyễn Thọ Anh Đức", "0392574023"));
        d.customer_list.add(new Customer("Nguyễn Gia Bảo", "0273941959"));
        d.customer_list.add(new Customer("Đặng Ngọc Ánh", "0649359393"));
        d.customer_list.add(new Customer("Phạm Văn Tuyên", "0523294295"));
        d.customer_list.add(new Customer("Nguyễn Ngọc Trung", "0548264292"));
        
        d.product_list.add(new Product("0001", "260300001", "Bánh mỳ Anh Đức", "cái", 15000, 10000, 30, "Đang bán", "15/11/2026"));
        d.product_list.add(new Product("0002", "260300002", "Bánh rán Bảo Bảo", "gói", 13000, 10000, 53, "Đang bán", "22/08/2027"));
        d.product_list.add(new Product("0003", "260300003", "Bánh tráng trộn Ngọc Ánh", "gói", 20000, 18000, 100, "Đang bán", "28/12/2026"));
        d.product_list.add(new Product("0004", "260300004", "Khoai tây Ngọc Trung", "gói", 17000, 12000, 25, "Đang bán", "05/06/2027"));
        d.product_list.add(new Product("0005", "260300005", "Nem cuộn Văn Tuyên", "gói", 17000, 10000, 26, "Đang bán", "18/11/2027"));
        d.product_list.add(new Product("0006", "260300006", "Nem chua Anh Đức", "gói", 30000, 26000, 219, "Đang bán", "20/12/2026"));
        d.product_list.add(new Product("0007", "260300007", "Chả cá Bảo Bảo", "gói", 17000, 10000, 41, "Đang bán", "09/09/2027"));
        d.product_list.add(new Product("0008", "260300008", "Thịt bò Ngọc Trung", "gói", 15000, 12000, 45, "Đang bán", "14/02/2028"));
        d.product_list.add(new Product("0009", "260300009", "Kem tràng tiền Ngọc Ánh", "cái", 35000, 30000, 37, "Đang bán", "05/12/2026"));
        d.product_list.add(new Product("0010", "260300010", "Xúc xích lắc Văn Tuyên", "gói", 22000, 13000, 123, "Đang bán", "12/12/2028"));
        d.product_list.add(new Product("0011", "260300011", "Bánh Oreo vị vani 133g", "gói", 19000, 14000, 24, "Đang bán", "21/05/2028"));
        d.product_list.add(new Product("0012", "260300012", "Bánh quy bơ Cosy 360g", "hộp", 52000, 38000, 4, "Đang bán", "30/11/2026"));
        d.product_list.add(new Product("0013", "260300013", "Kẹo Alpenliebe 120g", "gói", 23000, 16000, 20, "Đang bán", "16/03/2029"));
        d.product_list.add(new Product("0014", "260300014", "Snack Oishi tôm cay 40g", "gói", 7000, 4500, 85, "Đang bán", "25/01/2028"));
        d.product_list.add(new Product("0015", "260300015", "Socola KitKat 4 thanh", "gói", 29000, 21000, 40, "Đang bán", "19/09/2028"));
        d.product_list.add(new Product("0016", "260300016", "Coca-Cola lon 330ml", "lon", 10000, 7500, 120, "Đang bán", "10/01/2027"));
        d.product_list.add(new Product("0017", "260300017", "Pepsi chai 1.5L", "lon", 21000, 15500, 3, "Đang bán", "11/06/2028"));
        d.product_list.add(new Product("0018", "260300018", "Nước suối Aquafina 500ml", "chai", 6000, 3800, 160, "Đang bán", "23/02/2029"));
        d.product_list.add(new Product("0019", "260300019", "Trà xanh 0 độ 455ml", "chai", 10000, 6500, 56, "Đang bán", "04/08/2028"));
        d.product_list.add(new Product("0020", "260300020", "Sting dâu 330ml", "chai", 10000, 7000, 41, "Đang bán", "17/12/2027"));
        d.product_list.add(new Product("0021", "260300021", "Nước mắm Nam Ngư 500ml", "chai", 42000, 32000, 15, "Đang bán", "28/05/2029"));
        d.product_list.add(new Product("0022", "260300022", "Muối I-ốt 500g", "gói", 6000, 3500, 30, "Đang bán", "13/01/2029"));
        d.product_list.add(new Product("0023", "260300023", "Đường cát trắng", "gói", 25000, 19000, 42, "Đang bán", "06/07/2028"));
        d.product_list.add(new Product("0024", "260300024", "Bột ngọt Ajinomoto 400g", "gói", 36000, 27000, 5, "Đang bán", "25/12/2026"));
        d.product_list.add(new Product("0025", "260300025", "Dầu ăn Simply 1L", "chai", 62000, 48000, 18, "Đang bán", "02/03/2028"));
        d.product_list.add(new Product("0026", "260300026", "Hạt nêm Knorr 900g", "gói", 74000, 56000, 12, "Đang bán", "24/11/2028"));
        d.product_list.add(new Product("0027", "260300027", "Mì Hảo Hảo tôm chua cay", "gói", 4500, 3300, 210, "Đang bán", "09/05/2027"));
        d.product_list.add(new Product("0028", "260300028", "Thùng mì Hảo Hảo (30 gói)", "thùng", 128000, 98000, 6, "Đang bán", "15/08/2029"));
        d.product_list.add(new Product("0029", "260300029", "Mì Omachi sườn hầm", "gói", 8500, 6200, 70, "Đang bán", "31/01/2028"));
        d.product_list.add(new Product("0030", "260300030", "Gạo ST25", "kg", 32000, 24000, 96, "Đang bán", "18/06/2029"));
        d.product_list.add(new Product("0031", "260300031", "Sữa Vinamilk hộp 180ml", "hộp", 8500, 6200, 26, "Đang bán", "03/04/2028"));
        d.product_list.add(new Product("0032", "260300032", "Sữa đặc Ông Thọ", "lon", 26000, 19500, 18, "Đang bán", "26/09/2029"));
        d.product_list.add(new Product("0033", "260300033", "Sữa chua uống Probi", "chai", 6500, 4200, 18, "Đang bán", "18/12/2026"));
        d.product_list.add(new Product("0034", "260300034", "Nước rửa chén Sunlight 750ml", "chai", 39000, 29000, 20, "Đang bán", "29/07/2029"));
        d.product_list.add(new Product("0035", "260300035", "Giấy vệ sinh Pulppy 10 cuộn", "lốc", 62000, 46000, 14, "Đang bán", "07/12/2028"));
        d.product_list.add(new Product("0036", "260300036", "Bột giặt Omo 800g", "gói", 55000, 41000, 11, "Đang bán", "16/05/2029"));

        d.employee_list.add(new Employee("Chủ tiệm", "0912345678", d.account_list.get(0)));
        d.employee_list.add(new Employee("Nguyễn Thu Ngân", "0987654321", d.account_list.get(1)));
        d.employee_list.add(new Employee("Trần Minh Lan", "0918273645", d.account_list.get(2)));
        
        d.invoice_list.add(new Invoice(
            d.customer_list.get(0), d.employee_list.get(1), "19:02:10 26/12/2026", "Thành công",
            new ArrayList<>(Arrays.asList(
                new Line(Product.get_product(d.product_list, "0018"), 2),
                new Line(Product.get_product(d.product_list, "0023"), 1),
                new Line(Product.get_product(d.product_list, "0024"), 1)
            ))
        ));
        d.invoice_list.add(new Invoice(
            d.customer_list.get(3), d.employee_list.get(1), "14:42:54 25/12/2026", "Thành công",
            new ArrayList<>(Arrays.asList(
                new Line(Product.get_product(d.product_list, "0002"), 1),
                new Line(Product.get_product(d.product_list, "0010"), 1),
                new Line(Product.get_product(d.product_list, "0022"), 3),
                new Line(Product.get_product(d.product_list, "0014"), 2),
                new Line(Product.get_product(d.product_list, "0036"), 1)
            ))
        ));
        d.invoice_list.add(new Invoice(
            d.customer_list.get(5), d.employee_list.get(1), "13:23:59 25/12/2026", "Thành công",
            new ArrayList<>(Arrays.asList(
                new Line(Product.get_product(d.product_list, "0005"), 2),
                new Line(Product.get_product(d.product_list, "0012"), 1),
                new Line(Product.get_product(d.product_list, "0013"), 1),
                new Line(Product.get_product(d.product_list, "0019"), 1)
            ))
        ));
        d.invoice_list.add(new Invoice(
            d.customer_list.get(2), d.employee_list.get(1), "09:16:23 24/12/2026", "Thành công",
            new ArrayList<>(Arrays.asList(
                new Line(Product.get_product(d.product_list, "0002"), 1),
                new Line(Product.get_product(d.product_list, "0004"), 1),
                new Line(Product.get_product(d.product_list, "0007"), 3),
                new Line(Product.get_product(d.product_list, "0014"), 2),
                new Line(Product.get_product(d.product_list, "0016"), 2),
                new Line(Product.get_product(d.product_list, "0018"), 2),
                new Line(Product.get_product(d.product_list, "0023"), 2),
                new Line(Product.get_product(d.product_list, "0029"), 1)
            ))
        ));
        d.invoice_list.add(new Invoice(
            d.customer_list.get(1), d.employee_list.get(1), "09:12:44 24/12/2026", "Thành công",
            new ArrayList<>(Arrays.asList(
                new Line(Product.get_product(d.product_list, "0028"), 1),
                new Line(Product.get_product(d.product_list, "0010"), 1)
            ))
        ));
        d.invoice_list.add(new Invoice(
            d.customer_list.get(4), d.employee_list.get(1), "08:56:23 24/12/2026", "Thành công",
            new ArrayList<>(Arrays.asList(
                new Line(Product.get_product(d.product_list, "0018"), 5),
                new Line(Product.get_product(d.product_list, "0030"), 1)
            ))
        ));
        d.invoice_list.add(new Invoice(
            d.customer_list.get(3), d.employee_list.get(1), "08:45:01 24/12/2026", "Thành công",
            new ArrayList<>(Arrays.asList(
                new Line(Product.get_product(d.product_list, "0001"), 1),
                new Line(Product.get_product(d.product_list, "0032"), 1),
                new Line(Product.get_product(d.product_list, "0012"), 3),
                new Line(Product.get_product(d.product_list, "0015"), 2),
                new Line(Product.get_product(d.product_list, "0018"), 5),
                new Line(Product.get_product(d.product_list, "0013"), 1),
                new Line(Product.get_product(d.product_list, "0005"), 1),
                new Line(Product.get_product(d.product_list, "0023"), 1),
                new Line(Product.get_product(d.product_list, "0007"), 1),
                new Line(Product.get_product(d.product_list, "0009"), 2)                
            ))
        ));
        for (Invoice i : d.invoice_list) { i.update_product(); }
        
        d.vendor_list.add(new Vendor("Đại lý Bánh kẹo DucDuc", "Anh Đức", "0657483921", "Kho 3, KCN Quang Minh, Hà Nội"));
        d.vendor_list.add(new Vendor("Công ty CP Nước giải khát Miền Bắc", "Chị Hương", "0663271283", "88 Giải Phóng, Hà Nội"));
        d.vendor_list.add(new Vendor("Nhà phân phối Thực phẩm An Phát", "Anh Phát", "0912284295", "25 Lê Văn Lương, Hà Nội"));
        
        d.import_list.add(new Import(
            "26/03/2026", d.vendor_list.get(0),
            new ArrayList<>(Arrays.asList(
                new ImportLine(Product.get_product(d.product_list, "0011"), 40),
                new ImportLine(Product.get_product(d.product_list, "0014"), 100, 2),
                new ImportLine(Product.get_product(d.product_list, "0013"), 30)
            ))
        ));
        d.import_list.get(0).set_amount_paid(1481000);
        d.import_list.add(new Import(
            "18/12/2026", d.vendor_list.get(1),
            new ArrayList<>(Arrays.asList(
                new ImportLine(Product.get_product(d.product_list, "0016"), 150),
                new ImportLine(Product.get_product(d.product_list, "0019"), 60),
                new ImportLine(Product.get_product(d.product_list, "0020"), 60)
            ))
        ));
        d.import_list.get(1).set_amount_paid(1000000);
        d.import_list.add(new Import(
            "17/09/2026", d.vendor_list.get(2),
            new ArrayList<>(Arrays.asList(
                new ImportLine(Product.get_product(d.product_list, "0021"), 20),
                new ImportLine(Product.get_product(d.product_list, "0025"), 12)
            ))
        ));
    }
}
