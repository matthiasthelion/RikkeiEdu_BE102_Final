package org.example.models;

public class InvoiceDetail {
    int invoiceDetailId; String invoiceId; int productId; int quantity; double price;

    public InvoiceDetail() {
    }
    public InvoiceDetail(int invoiceDetailId, String invoiceId, int productId, int quantity, double price) {
        this.invoiceDetailId = invoiceDetailId;
        this.invoiceId = invoiceId;
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
    }

    public InvoiceDetail(String invoiceId, int productId, int quantity, double unitPrice) {
        this.invoiceId = invoiceId;
        this.productId = productId;
        this.quantity = quantity;
        this.price = unitPrice;
    }

    public int getInvoiceDetailId() {
        return invoiceDetailId;
    }

    public void setInvoiceDetailId(int invoiceDetailId) {
        this.invoiceDetailId = invoiceDetailId;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return price;
    }

    public void setUnitPrice(double price) {
        this.price = price;
    }

    public double getTotalPrice(){
        return price * quantity;
    }
}
