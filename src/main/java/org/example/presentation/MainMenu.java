package org.example.presentation;

import org.example.dao.CustomerDAOImpl;
import org.example.models.Customer;
import org.example.models.Product;
import org.example.utils.DBConnectionUtil;

import java.util.List;
import java.util.Scanner;

public class MainMenu {
    public static void ProductMgmt(){
        System.out.println("----- QUẢN LÝ SẢN PHẨM -----\n"+
                "1. Hiển thị danh sách sản phẩm\n"+
                "2. Thêm sản phẩm mới\n"+
                "3. Cập nhật thông tin sản phẩm\n"+
                "4. Xóa sản phẩm theo mã\n"+
                "5. Tìm kiếm theo hãng\n"+
                "6. Tìm kiếm theo khoảng giá\n"+
                "7. Sản phẩm đang tồn kho\n"+
                "8. Về menu chính");
        int choiceInt = 0;
        Scanner sc = new Scanner(System.in);
        String choice;
        while (choiceInt < 1 || choiceInt > 5) {
            choice = sc.nextLine();
            try{choiceInt = Integer.parseInt(choice);} catch (NumberFormatException e) {
                System.err.println("[Menu chính] Option không hợp lệ.");
            }

            switch (choiceInt){
                case 1:

                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;

                case 8:
                    init();
                    break;
                default:
                    System.out.println("Option không hợp lệ.");
            }}

    }

    public static void CustomerMgmt(){
        System.out.println("----- QUẢN LÝ KHÁCH HÀNG -----\n"+
                "1. Hiển thị danh sách khách hàng\n"+
                "2. Thêm khách mới\n"+
                "3. Cập nhật thông tin khách hàng\n"+
                "4. Xóa khách hàng theo mã\n"+
                "5. Về menu chính");
        int choiceInt = 0;
        Scanner sc = new Scanner(System.in);
        String choice;
        while (choiceInt < 1 || choiceInt > 5) {
            choice = sc.nextLine();
            try{choiceInt = Integer.parseInt(choice);} catch (NumberFormatException e) {
                System.err.println("[Menu QLKH] Option không hợp lệ.");
            }

            switch (choiceInt){
                case 1:
                    CustomerDAOImpl customerDAO = new CustomerDAOImpl();
                    List<Customer> customers = customerDAO.getAllCustomer();
                    for (Customer customer : customers) {
                        System.out.println(customer.toString());
                    }
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;

                case 5:
                    init();
                    break;
                default:
                    System.out.println("Option không hợp lệ.");
            }}

    }

    public static void init(){
        System.out.println("----- RIKKEI PHONE SHOP - MENU CHÍNH -----");
        System.out.println("1. Quản lý sản phẩm");
        System.out.println("2. Quản lý khách hàng");
        System.out.println("3. Quản lý hóa đơn");
        System.out.println("4. Thống kê doanh thu");
        System.out.println("5. Thoát");
        int choiceInt = 0;
        Scanner sc = new Scanner(System.in);
        String choice;
        while (choiceInt < 1 || choiceInt > 5) {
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
                break;
            case 4:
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
