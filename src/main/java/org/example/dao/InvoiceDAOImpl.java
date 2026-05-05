package org.example.dao;

import org.example.models.Customer;
import org.example.models.Invoice;
import org.example.models.InvoiceDetail;
import org.example.utils.DBConnectionUtil;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class InvoiceDAOImpl implements InvoiceDAO{

    @Override
    public List<Invoice> getAllInvoice() {
        List<Invoice> invoices = new ArrayList<>();
        Connection con;
        CallableStatement cs = null;
        ResultSet rs = null;

        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("select * from invoice;");
            rs = cs.executeQuery();
            while (rs.next()) {
                Invoice invoice = new Invoice(rs.getString("id"),
                        rs.getInt("customer_id"),
                        rs.getTimestamp("created_at").toLocalDateTime(),
                        rs.getDouble("total_amount"));
                invoices.add(invoice);
            }
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,rs);
        }
        return invoices;
    }

    @Override
    public Invoice getInvoiceById(String id) {
        Connection con;
        CallableStatement cs = null;
        ResultSet rs = null;
        con = DBConnectionUtil.getConnection();
        Invoice invoice = new Invoice();
        try {
            cs = con.prepareCall("select * from invoice i where id = ?;");
            cs.setString(1, id);
            rs = cs.executeQuery();
            while (rs.next()) {
                invoice = new Invoice(
                    rs.getString("id"),
                    rs.getInt("customer_id"),
                    rs.getTimestamp("created_at").toLocalDateTime(),
                    rs.getDouble("total_amount")
                );
            }
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,rs);
        }
        return invoice;
    }

    public List<InvoiceDetail> getInvoiceDetailByInvoiceId(String id) {
        List<InvoiceDetail> invoiceDetails = new ArrayList<>();
        Connection con;
        CallableStatement cs = null;
        ResultSet rs = null;
        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("select * from invoice_details where invoice_id = ?;");
            cs.setString(1, id);
            rs = cs.executeQuery();
            while (rs.next()) {
                InvoiceDetail invoiceDetail = new InvoiceDetail(
                        rs.getInt("id"),
                        rs.getString("invoice_id"),
                        rs.getInt("product_id"),
                        rs.getInt("quantity"),
                        rs.getDouble("unit_price"));
                invoiceDetails.add(invoiceDetail);
            }
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,rs);
        }
        return invoiceDetails;
    }

    @Override
    public void addInvoice(Customer c, List<InvoiceDetail> invoiceDetails) {
        Invoice invoice = new Invoice(invoiceDetails.get(0).getInvoiceId(), c.getId(), LocalDateTime.now(), (double)0);
        Connection con;
        CallableStatement cs = null;
        ResultSet rs = null;
        con = DBConnectionUtil.getConnection();
        double totalAmount = 0;
        try{
            con.setAutoCommit(false);
            for (InvoiceDetail invoiceDetail : invoiceDetails) {
                totalAmount += invoiceDetail.getUnitPrice() * invoiceDetail.getQuantity();
            }
            cs = con.prepareCall("insert into invoice (id, customer_id, created_at, total_amount) values (?,?,?,?);");
            cs.setInt(2, c.getId());
            cs.setTimestamp(3, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            cs.setDouble(4, totalAmount);
            cs.setString(1, invoice.getId());
            cs.executeUpdate();
            for (InvoiceDetail invoiceDetail : invoiceDetails) {
                cs = con.prepareCall("insert into invoice_details (invoice_id, product_id, quantity, unit_price) values (?,?,?,?);");
                cs.setString(1, invoiceDetail.getInvoiceId());
                cs.setInt(2, invoiceDetail.getProductId());
                cs.setInt(3, invoiceDetail.getQuantity());
                cs.setDouble(4, invoiceDetail.getUnitPrice());
                cs.executeUpdate();


                cs = con.prepareCall("update product set stock = stock - ? where id = ?;");
                cs.setInt(1, invoiceDetail.getQuantity());
                cs.setInt(2, invoiceDetail.getProductId());
            }
            con.commit();
        }catch (SQLException e) {
            try {
                con.rollback();
            } catch (SQLException ex) {
                System.err.println(e);
            }
            System.err.println(e);
        } finally {
            try{
                con.setAutoCommit(true);
                DBConnectionUtil.closeAll(con,cs,rs);
            } catch (SQLException e) {
                System.err.println(e);
            }
        }

    }
}
