package com.example.payment;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final CustomerClient customerClient;

    public PaymentController(CustomerClient customerClient) {
        this.customerClient = customerClient;
    }

    @GetMapping("/validate/{id}")
    public String validatePayment(@PathVariable String id) {
        CustomerResponse customer = customerClient.getCustomer(id);
        if ("ACTIVE".equals(customer.getStatus())) {
            return "Customer " + id + " is eligible for payment";
        }
        return "Customer " + id + " is not eligible for payment";
    }
}
