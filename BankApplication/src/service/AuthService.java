package service;

import domain.Customer;
import exception.AuthExc;
import repository.CustomerRepository;

public class AuthService {

    private CustomerRepository customerRepository;

    public AuthService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void register(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        Customer existing = customerRepository.findByEmail(customer.getEmail());
        if (existing != null) {
            throw new RuntimeException("Email already registered");
        }

        customerRepository.save(customer);
        System.out.println("Customer registered successfully: " + customer.getName());
    }

    public Customer login(String email, String password) throws AuthExc {
        if (email == null || email.isEmpty() || password == null || password.isEmpty()) {
            throw new AuthExc("Email or password cannot be empty");
        }

        Customer c = customerRepository.findByEmail(email);
        if (c == null || !c.getPassword().equals(password)) {
            throw new AuthExc("Invalid credentials");
        }

        System.out.println("Login successful for: " + c.getName());
        return c;
    }
}