package com.example.payment;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CustomerClient {
    private final RestClient restClient;

    public CustomerClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public CustomerResponse getCustomer(String customerId) {
        return restClient.get()
                .uri("http://localhost:8081/api/customers/{id}", customerId)
                .retrieve()
                .body(CustomerResponse.class);
    }
}
