package org.example.dao;

import org.example.models.Customer;

import java.util.List;

public interface CustomerDAO {
    List<Customer> getAllCustomer();
    Customer getCustomerById(int id);
    void addCustomer(Customer customer);
    void updateCustomer(Customer customer);
    void deleteCustomer(int id);
}
