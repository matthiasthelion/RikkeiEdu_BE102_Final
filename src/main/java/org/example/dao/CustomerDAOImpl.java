package org.example.dao;

import org.example.models.Customer;
import org.example.utils.DBConnectionUtil;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAOImpl implements CustomerDAO{

    @Override
    public List<Customer> getAllCustomer() {
        List<Customer> customers = new ArrayList<>();
        Connection con;
        CallableStatement cs = null;
        ResultSet rs = null;

        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("select * from customer;");
            rs = cs.executeQuery();
            while (rs.next()) {
                Customer customer = new Customer();
                customer.setId(rs.getInt("id"));
                customer.setName(rs.getString("name"));
                customer.setAddress(rs.getString("address"));
                customer.setPhone(rs.getString("phone"));
                customer.setEmail(rs.getString("email"));
                customers.add(customer);
            }
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,rs);
        }
        return customers;
    }

    @Override
    public Customer getCustomerById(int id) {
        Connection con;
        CallableStatement cs = null;
        ResultSet rs = null;
        Customer customer = new Customer();
        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("select * from customer where id = ?;");
            cs.setInt(1, id);

            rs = cs.executeQuery();
            while (rs.next()) {

                customer.setId(rs.getInt("id"));
                customer.setName(rs.getString("name"));
                customer.setAddress(rs.getString("address"));
                customer.setPhone(rs.getString("phone"));
                customer.setEmail(rs.getString("email"));
            }
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,rs);
        }
        return customer;
    }

    public Customer getCustomerByPhoneNumber(String phoneNumber) {
        Connection con;
        CallableStatement cs = null;
        ResultSet rs = null;
        Customer customer = new Customer();
        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("select * from customer where phone = ?;");
            cs.setString(1, phoneNumber);
            rs = cs.executeQuery();
            while (rs.next()) {

                customer.setId(rs.getInt("id"));
                customer.setName(rs.getString("name"));
                customer.setAddress(rs.getString("address"));
                customer.setPhone(rs.getString("phone"));
                customer.setEmail(rs.getString("email"));
            }
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,rs);
        }
        return customer;
    }

    @Override
    public void addCustomer(Customer customer) {
        Connection con;
        CallableStatement cs = null;
        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("insert into customer (name, address, phone, email) values (?,?,?,?);");
            cs.setString(1, customer.getName());
            cs.setString(2, customer.getAddress());
            cs.setString(3, customer.getPhone());
            cs.setString(4, customer.getEmail());

            int rs = cs.executeUpdate();
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,null);
        }
        return;
    }

    @Override
    public void updateCustomer(Customer customer) {
        Connection con;
        CallableStatement cs = null;
        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("update customer set name = ?, address = ?, phone = ?, email = ? where id = ?;");
            cs.setString(1, customer.getName());
            cs.setString(2, customer.getAddress());
            cs.setString(3, customer.getPhone());
            cs.setString(4, customer.getEmail());
            cs.setInt(5, customer.getId());

            int rs = cs.executeUpdate();
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,null);
        }
        return;
    }

    @Override
    public void deleteCustomer(int id) {
        Connection con;
        CallableStatement cs = null;
        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("delete from customer where id = ?;");
            cs.setInt(1, id);

            int rs = cs.executeUpdate();
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,null);
        }
        return;
    }
}
