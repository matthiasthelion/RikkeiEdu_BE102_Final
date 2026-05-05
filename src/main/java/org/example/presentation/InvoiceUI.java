package org.example.presentation;

import org.example.dao.CustomerDAOImpl;
import org.example.dao.InvoiceDAOImpl;
import org.example.dao.ProductDAOImpl;
import org.example.models.Customer;
import org.example.models.Invoice;
import org.example.models.InvoiceDetail;
import org.example.models.Product;
import org.example.utils.DBConnectionUtil;
import org.example.utils.DataValidationUtils;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InvoiceUI {


    public static void WriteInvoice() {
        Scanner sc = new Scanner(System.in);
        CustomerDAOImpl customerDAO = new CustomerDAOImpl();
        InvoiceDAOImpl invoiceDAO = new InvoiceDAOImpl();
        ProductDAOImpl productDAO = new ProductDAOImpl();
        String phone = "";
        while (true){
            System.out.println("Nhập số điện thoại khách hàng");
            phone = sc.nextLine();
            if(DataValidationUtils.isPhoneValid(phone)) break;
            else {
                System.out.println("Số điện thoại không hợp lệ");
            }
        }
        Customer c = customerDAO.getCustomerByPhoneNumber(phone);
        if(c == null) {
            System.out.println("Không tìm thấy thông tin khách hàng.");
            return;
        }else{
            System.out.println("Thông tin khách hàng:");
            System.out.println(c.getName());
            System.out.println(c.getAddress());
        }
        List<InvoiceDetail> invoiceDetails = new ArrayList<>();
        Product p = new Product();
        int prodcount = 0;
        double totalPrice = 0;
        String pds = "";
        String invoiceId = DataValidationUtils.getInvoiceID();
        while (true){
            System.out.print("Nhập mã sản phẩm: ");
            pds = sc.nextLine();
            if(pds.equals("end")) break;
            p = productDAO.getProductById(DataValidationUtils.parseInt(pds));
            //System.out.println(p.toString());
            if (p == null) {
                System.out.println("Không tìm thấy thông tin sản phẩm.");
                continue;
            }
            System.out.println(p.getName() + " - " + p.getBrand());
            System.out.println(p.getFormattedPrice());
            System.out.print("Nhập số lượng mua: ");
            prodcount = DataValidationUtils.parseInt(sc.nextLine());
            if(prodcount <= 0) continue;
            if(prodcount > p.getStock()) {
                System.err.printf("Kho hàng không còn đủ. Hiện còn %d sản phẩm.\n", p.getStock());
                continue;
            }
            invoiceDetails.add(new InvoiceDetail(invoiceId, p.getId(), prodcount, p.getPrice()));
            totalPrice += prodcount * p.getPrice();
        }
        DecimalFormat df = new DecimalFormat("###,###,###");
        System.out.println("Mã hóa đơn: " + invoiceId);
        System.out.println("Tổng giá trị đơn hàng: " + df.format(totalPrice).replace(',', ' ') + " VND");
        invoiceDAO.addInvoice(c, invoiceDetails);
        System.out.println("Tạo hóa đơn thành công");
    }

    public static void PrintInvoice(String invoiceId) {
        InvoiceDAOImpl invoiceDAO = new InvoiceDAOImpl();
        CustomerDAOImpl customerDAO = new CustomerDAOImpl();
        ProductDAOImpl productDAO = new ProductDAOImpl();
        Invoice invoice = invoiceDAO.getInvoiceById(invoiceId);
        Customer c = customerDAO.getCustomerById(invoice.getCustomerId());
        DecimalFormat df = new DecimalFormat("###,###,###");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        Product p = new Product();
        double totalPrice = invoice.getTotal();
        System.out.println("RikkeiPhone Shop");
        System.out.println("Phường Hà Đông, Hà Nội");
        System.out.println("Khách hàng:");
        System.out.println(c.getName());
        System.out.println(c.getAddress());
        System.out.printf("Số điện thoại: %s\n", c.getPhone());
        List<InvoiceDetail> invoiceDetails = invoiceDAO.getInvoiceDetailByInvoiceId(invoiceId);
        System.out.printf("Có %d sản phẩm:\n", invoiceDetails.size());
        System.out.println("--------------------------------");
        for (InvoiceDetail invoiceDetail : invoiceDetails){
            p = productDAO.getProductById(invoiceDetail.getProductId());
            System.out.printf("%s - %s\n%d x %s VND = %s VND\n",
                    p.getName(),
                    p.getBrand(),
                    invoiceDetail.getQuantity(),
                    df.format(invoiceDetail.getUnitPrice()).replace(',', ' '),
                    df.format(invoiceDetail.getQuantity() * invoiceDetail.getUnitPrice()).replace(',', ' '));
        }
        System.out.println("--------------------------------");
        System.out.println("Tổng giá trị: " + df.format(totalPrice).replace(',', ' ') + " VND");
        System.out.println("Ngày giờ lập hóa đơn: " + invoice.getTimestamp().format(formatter) + " (TP Hà Nội)");



    }
}
