package com.example.customer;

public class Customer {
    private String customerId;
    private String name;
    private String status;

    public Customer() {}
    public Customer(String customerId, String name, String status) {
        this.customerId = customerId;
        this.name = name;
        this.status = status;
    }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
