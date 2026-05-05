package org.example.presentation;

import org.example.dao.CustomerDAOImpl;
import org.example.dao.InvoiceDAOImpl;
import org.example.dao.ProductDAOImpl;
import org.example.models.Customer;
import org.example.models.Invoice;
import org.example.models.Product;
import org.example.utils.DBConnectionUtil;
import org.example.utils.DataValidationUtils;

import java.util.List;
import java.util.Scanner;

public class MainMenu {


    public static void InvoiceSearch() {
        System.out.println("----- TÌM KIẾM HÓA ĐƠN -----\n" +
                "1. Tìm theo tên khách hàng\n" +
                "2. Tìm theo ngày lập hóa đơn");
        int choiceInt = -1;
        Scanner sc = new Scanner(System.in);
        String choice;
        while (choiceInt ==-1) {
            choice = sc.nextLine();
            try {
                choiceInt = Integer.parseInt(choice);
            } catch (NumberFormatException e) {
                System.err.println("[Menu TK hóa đơn] Option không hợp lệ.");
            }

            switch (choiceInt) {
                case 1:

                    break;
                case 2:

                    break;
                default:
                    System.out.println("[Menu TK hóa đơn] Option không hợp lệ.");
                    break;
            }
        }
    }
    public static void InvoiceMgmt(){
        while (true) {
            System.out.println("----- QUẢN LÝ HÓA ĐƠN -----\n" +
                    "1. Hiển thị danh sách hóa đơn\n" +
                    "2. Lập hóa đơn\n" +
                    "3. Tìm kiếm hóa đơn\n" +
                    "4. In lại hóa đơn\n" +
                    "5. Về menu chính");

            int choiceInt = -1;
            Scanner sc = new Scanner(System.in);
            String choice;
            while (choiceInt ==-1) {
                choice = sc.nextLine();
                try {
                    choiceInt = Integer.parseInt(choice);
                } catch (NumberFormatException e) {
                    System.err.println("[Menu QL hóa đơn] Option không hợp lệ.");
                }
                InvoiceDAOImpl invoiceDAO = new InvoiceDAOImpl();
                switch (choiceInt) {
                    case 1:
                        List<Invoice> invoices = invoiceDAO.getAllInvoice();
                        for (Invoice inv: invoices) {
                            System.out.println(inv.toString());
                        }
                        break;
                    case 2:
                        InvoiceUI.WriteInvoice();
                        break;
                    case 3:
                        InvoiceSearch();
                        break;
                    case 4:
                        System.out.println("Nhập mã hóa đơn cần in lại");
                        String invoiceIDR = sc.nextLine();
                        InvoiceUI.PrintInvoice(invoiceIDR);
                        break;
                    case 5:
                        init();
                        break;
                    default:
                        System.out.println("[Menu QL hóa đơn] Option không hợp lệ.");
                        break;
                }
            }
        }
    }
    public static void ProductMgmt() {
        while (true) {
            ProductDAOImpl productDAO = new ProductDAOImpl();
            System.out.println("----- QUẢN LÝ SẢN PHẨM -----\n" +
                    "1. Hiển thị danh sách sản phẩm\n" +
                    "2. Thêm sản phẩm mới\n" +
                    "3. Cập nhật thông tin sản phẩm\n" +
                    "4. Xóa sản phẩm theo mã (chỉ khi đã ngừng kinh doanh)\n" +
                    "5. Tìm kiếm theo hãng\n" +
                    "6. Tìm kiếm theo khoảng giá\n" +
                    "7. Sản phẩm đang tồn kho\n" +
                    "8. Về menu chính");

            int choiceInt = -1;
            Scanner sc = new Scanner(System.in);
            String choice;
            while (choiceInt == -1) {
                choice = sc.nextLine();
                try {
                    choiceInt = Integer.parseInt(choice);
                } catch (NumberFormatException e) {
                    System.err.println("[Menu QLSP] Option không hợp lệ.");
                }

                switch (choiceInt) {
                    case 1:
                        List<Product> products = productDAO.getAllProduct();
                        for (Product pdt : products) {
                            System.out.println(pdt.toString());
                        }
                        break;
                    case 2:
                        System.out.print("Nhập tên sản phẩm mới: ");
                        String name = sc.nextLine();
                        System.out.print("Nhập tên hãng sản xuất sản phẩm: ");
                        String brand = sc.nextLine();
                        System.out.println("Nhập giá sản phẩm");
                        double price = -1;
                        while (price == -1){
                            System.out.println("Nhập giá sản phẩm");
                            price = DataValidationUtils.parsePrice(sc.nextLine());
                        }
                        int stock = -1;
                        while (stock < 0){
                            System.out.println("Nhập số lượng tồn kho ban đầu");
                            stock = DataValidationUtils.parseInt(sc.nextLine());
                        }
                        productDAO.addProduct(new Product(name, brand, price, stock));
                        break;
                    case 3:
                        int productIDU = -1;
                        while (productIDU == -1){
                            System.out.println("Nhập mã sản phẩm cần cập nhật");
                            productIDU = DataValidationUtils.parseInt(sc.nextLine());
                        }
                        Product productU = productDAO.getProductById(productIDU);
                        System.out.println("Thông tin gốc: " + productU.toString());
                        System.out.print("Nhập tên mới cho sản phẩm: ");
                        name = sc.nextLine();
                        if(!name.isEmpty()) productU.setName(name);
                        System.out.print("Nhập tên hãng sản xuất sản phẩm: ");
                        brand = sc.nextLine();
                        if(!brand.isEmpty()) productU.setBrand(brand);
                        System.out.println("Nhập giá sản phẩm");
                        price = -1;
                        while (price == -1){
                            System.out.println("Nhập giá sản phẩm");
                            price = DataValidationUtils.parsePrice(sc.nextLine());
                            if(price != -1) {productU.setPrice(price); break;}
                        }
                        productDAO.updateProduct(productU);
                        break;
                    case 4:
                        int productIDD = -1;
                        while (productIDD == -1){
                            System.out.println("Nhập mã sản phẩm đã ngừng kinh doanh");
                            productIDD = DataValidationUtils.parseInt(sc.nextLine());
                        }
                        Product productD = productDAO.getProductById(productIDD);
                        System.out.printf("%s - %s\n", productD.getName(), productD.getBrand());
                        System.out.println("Xác nhận xóa? (yes/no):");
                        String confirm = sc.nextLine();
                        if(confirm.equalsIgnoreCase("yes")) productDAO.deleteProduct(productIDD);
                        break;
                    case 5:
                        System.out.print("Nhập hãng sản phẩm cần tìm: ");
                        String brandSearch = sc.nextLine();
                        products = productDAO.getProductsByBrand(brandSearch);
                        if(products.isEmpty()){
                            System.out.println("Không có sản phẩm nào.");
                        }else{
                            System.out.println("Tìm thấy "+String.format("%02d",products.size())+" sản phẩm.");
                            for (Product pdt : products) {
                                System.out.println(pdt.toString());
                            }
                        }
                        break;
                    case 6:
                        System.out.println("Nhập khoảng giá sản phẩm cần tìm");
                        System.out.print("Giá thấp nhất: ");
                        Double minPrice = DataValidationUtils.parsePrice(sc.nextLine());
                        System.out.print("Giá cao nhất: ");
                        Double maxPrice = DataValidationUtils.parsePrice(sc.nextLine());
                        products = productDAO.getProductsByPriceRange(minPrice, maxPrice);
                        if(products.isEmpty()){
                            System.out.println("Không có sản phẩm nào.");
                        }else{
                            System.out.println("Tìm thấy "+String.format("%02d",products.size())+" sản phẩm.");
                            for (Product pdt : products) {
                                System.out.println(pdt.toString());
                            }
                        }
                        break;
                    case 7:
                        System.out.print("Các sản phẩm tồn kho: ");
                        products = productDAO.getProductsInStock();
                        if(products.isEmpty()){
                            System.out.println("Không có sản phẩm nào.");
                        }else{
                            System.out.println("Tìm thấy "+String.format("%02d",products.size())+" sản phẩm.");
                            for (Product pdt : products) {
                                System.out.println(pdt.toString());
                            }
                        }
                        break;
                    case 8:
                        init();
                        break;
                    default:
                        System.out.println("[Menu QLSP] Option không hợp lệ.");
                        break;
                }
            }
        }
    }

    public static void CustomerMgmt(){
        while(true) {
            CustomerDAOImpl customerDAO = new CustomerDAOImpl();
            System.out.println("----- QUẢN LÝ KHÁCH HÀNG -----\n" +
                    "1. Hiển thị danh sách khách hàng\n" +
                    "2. Thêm khách mới\n" +
                    "3. Cập nhật thông tin khách hàng\n" +
                    "4. Xóa khách hàng theo mã\n" +
                    "5. Về menu chính");
            int choiceInt = -1;
            Scanner sc = new Scanner(System.in);
            String choice;
            while (choiceInt == -1) {
                choice = sc.nextLine();
                try {
                    choiceInt = Integer.parseInt(choice);
                } catch (NumberFormatException e) {
                    System.err.println("[Menu QLKH] Option không hợp lệ.");
                }

                switch (choiceInt) {
                    case 1:

                        List<Customer> customers = customerDAO.getAllCustomer();
                        for (Customer customer : customers) {
                            System.out.println(customer.toString());
                        }
                        break;
                    case 2:
                        System.out.print("Nhập tên khách hàng mới: ");
                        String name = sc.nextLine();
                        String phone = "";
                        while (!DataValidationUtils.isPhoneValid(phone)){
                            System.out.print("Nhập số điện thoại khách hàng: ");
                            phone = sc.nextLine();
                            if(!DataValidationUtils.isPhoneValid(phone)) System.err.println("Số điện thoại không hợp lệ");
                        }
                        System.out.print("Nhập email khách hàng: ");
                        String email = sc.nextLine();
                        System.out.print("Nhập địa chỉ khách hàng");
                        String address = sc.nextLine();
                        customerDAO.addCustomer(new Customer(name, phone, email, address));
                        break;
                    case 3:
                        int customerIDU = -1;
                        while (customerIDU == -1){
                            System.out.println("Nhập mã khách hàng cần cập nhật");
                            customerIDU = DataValidationUtils.parseInt(sc.nextLine());
                        }
                        Customer customerU = customerDAO.getCustomerById(customerIDU);
                        System.out.println("Thông tin gốc: " + customerU.toString());
                        System.out.print("Nhập tên khách hàng: ");
                        name = sc.nextLine();
                        if(!name.isEmpty()) customerU.setName(name);
                        phone = "";
                        while (!DataValidationUtils.isPhoneValid(phone)){
                            System.out.print("Nhập số điện thoại khách hàng: ");
                            phone = sc.nextLine();
                            if(!DataValidationUtils.isPhoneValid(phone)) System.err.println("Số điện thoại không hợp lệ");
                            else if(!phone.isEmpty()) customerU.setPhone(phone);
                        }
                        System.out.print("Nhập email khách hàng: ");
                        email = sc.nextLine();
                        if(!email.isEmpty()) customerU.setEmail(email);
                        System.out.print("Nhập địa chỉ khách hàng");
                        address = sc.nextLine();
                        if(!address.isEmpty()) customerU.setAddress(address);
                        customerDAO.updateCustomer(customerU);
                        break;
                    case 4:
                        int customerIDD = -1;
                        while (customerIDD == -1){
                            System.out.println("Nhập mã khách hàng cần xóa");
                            customerIDU = DataValidationUtils.parseInt(sc.nextLine());
                        }
                        Customer customerD = customerDAO.getCustomerById(customerIDD);
                        System.out.printf("%s - %s\n", customerD.getName(), customerD.getAddress());
                        System.out.println("Xác nhận xóa? (yes/no):");
                        String confirm = sc.nextLine();
                        if(confirm.equalsIgnoreCase("yes")) customerDAO.deleteCustomer(customerIDD);
                        break;
                    case 5:
                        init();
                        break;
                    default:
                        System.out.println("[Menu QLKH] Option không hợp lệ.");
                }
            }
        }
    }

    public static void init(){
        System.out.println("----- RIKKEI PHONE SHOP - MENU CHÍNH -----");
        System.out.println("1. Quản lý sản phẩm");
        System.out.println("2. Quản lý khách hàng");
        System.out.println("3. Quản lý hóa đơn");
        System.out.println("4. Thống kê doanh thu");
        System.out.println("5. Thoát");
        int choiceInt = -1;
        Scanner sc = new Scanner(System.in);
        String choice;
        while (choiceInt ==-1) {
            choice = sc.nextLine();
            try{choiceInt = Integer.parseInt(choice);} catch (NumberFormatException e) {
                System.err.println("[Menu chính] Option không hợp lệ.");
            }

        switch (choiceInt){
            case 1:
                ProductMgmt();
                break;
            case 2:
                CustomerMgmt();
                break;
            case 3:
                InvoiceMgmt();
                break;
            case 4:
                System.out.println("Chức năng đang phát triển.");
                break;
            case 5:
                DBConnectionUtil.closeAll(null, null, null);
                System.exit(0);
                break;
                default:
                    System.out.println("Option không hợp lệ.");
        }}
    }
}
