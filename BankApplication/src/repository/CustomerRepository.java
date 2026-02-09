package repository;

import domain.Customer;
import java.util.HashMap;
import java.util.Map;

public class CustomerRepository {

    private Map<String, Customer> customerMap = new HashMap<>();

    public void save(Customer customer) {
        customerMap.put(customer.getCustomerId(), customer);
    }

    public Customer findById(String customerId) {
        return customerMap.get(customerId);
    }

    public Customer findByEmail(String email) {
        for (Customer c : customerMap.values()) {
            if (c.getEmail().equals(email)) {
                return c;
            }
        }
        return null;
    }
}