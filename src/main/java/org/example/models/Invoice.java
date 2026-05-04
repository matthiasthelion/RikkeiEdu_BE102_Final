package org.example.models;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Invoice {
    String id; int customerId; LocalDateTime timestamp; double total;

    public Invoice() {
    }

    public Invoice(String id, int customerId, LocalDateTime timestamp, double total) {
        this.id = id;
        this.customerId = customerId;
        this.timestamp = timestamp;
        this.total = total;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("###,###,###");
        return "Invoice{" +
                "id='" + id + '\'' +
                ", customerId=" + customerId +
                ", timestamp=" + timestamp +
                ", total=" +  df.format(total).replace(',', ' ') +
                " VND}";
    }
}
