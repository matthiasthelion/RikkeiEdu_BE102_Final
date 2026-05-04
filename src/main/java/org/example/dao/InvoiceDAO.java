package org.example.dao;

import org.example.models.Customer;
import org.example.models.Invoice;
import org.example.models.InvoiceDetail;

import java.util.List;

public interface InvoiceDAO {
    List<Invoice> getAllInvoice();
    Invoice getInvoiceById(String id);

    void addInvoice(Customer c, List<InvoiceDetail> invoiceDetails);
}
