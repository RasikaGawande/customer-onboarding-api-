package com.novabank.onboarding;
import java.util.HashMap;
import java.util.Map;
class CustomerRepository {
    private final Map<String, Customer> customers = new HashMap<>();
    void save(Customer customer) { customers.put(customer.id(), customer); }
    Customer find(String id) { return customers.get(id); }
}
