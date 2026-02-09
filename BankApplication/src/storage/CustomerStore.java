package storage;

import domain.Customer;
import java.util.HashMap;
import java.util.Map;

public class CustomerStore {

    private final Map<String, Customer> customerMap = new HashMap<>();

    public void save(Customer customer) {
        customerMap.put(customer.getCustomerId(), customer);
    }

    public Customer findById(String customerId) {
        return customerMap.get(customerId);
    }

    public Customer findByEmail(String email) {
        for (Customer customer : customerMap.values()) {
            if (customer.getEmail().equals(email)) {
                return customer;
            }
        }
        return null;
    }
}