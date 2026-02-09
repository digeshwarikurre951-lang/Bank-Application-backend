package service;

import domain.Account;
import domain.AccountStatus;
import domain.Customer;
import exception.BusinessExc;
import repository.AccountRepository;
import repository.CustomerRepository;

public class BankService {

    private AccountRepository accountRepository;
    private CustomerRepository customerRepository;

    public BankService(AccountRepository accountRepository,
                       CustomerRepository customerRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    public Account openAccount(String customerId) throws BusinessExc {
        if (customerId == null || customerId.isEmpty()) {
            throw new BusinessExc("Customer ID cannot be null or empty");
        }

        Customer customer = customerRepository.findById(customerId);
        if (customer == null) {
            throw new BusinessExc("Customer not found");
        }

        Account existing = accountRepository.findByCustomerId(customerId);
        if (existing != null) {
            throw new BusinessExc("Account already exists for customer");
        }

        Account account = new Account(
                generateAccountNumber(),
                customerId,
                0.0,
                AccountStatus.ACTIVE
        );

        accountRepository.save(account);
        System.out.println("Account opened successfully for: " + customer.getName() +
                           " | Account Number: " + account.getAccountNumber());
        return account;
    }


    public Account getAccountDetails(String accountNumber) throws BusinessExc {
        if (accountNumber == null || accountNumber.isEmpty()) {
            throw new BusinessExc("Account number cannot be null or empty");
        }

        Account account = accountRepository.findByAccountNumber(accountNumber);
        if (account == null) {
            throw new BusinessExc("Account not found");
        }

        return account;
    }

    public void closeAccount(String accountNumber) throws BusinessExc {
        if (accountNumber == null || accountNumber.isEmpty()) {
            throw new BusinessExc("Account number cannot be null or empty");
        }

        Account account = accountRepository.findByAccountNumber(accountNumber);
        if (account == null) {
            throw new BusinessExc("Account not found");
        }

        if (account.getStatus() == AccountStatus.CLOSED) {
            throw new BusinessExc("Account already closed");
        }

        if (account.getBalance() != 0) {
            throw new BusinessExc("Balance must be zero to close account");
        }

        account.setStatus(AccountStatus.CLOSED);
        accountRepository.update(account);

        System.out.println("Account closed successfully: " + accountNumber);
    }

    private String generateAccountNumber() {
        return "ACC" + System.currentTimeMillis();
    }
}