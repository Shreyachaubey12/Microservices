package com.example.customer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable String id) {
        return new Customer("C101", "Rahul", "ACTIVE");
    }
}
