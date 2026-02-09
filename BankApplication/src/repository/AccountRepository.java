package repository;

import domain.Account;
import java.util.HashMap;
import java.util.Map;

public class AccountRepository {

    private Map<String, Account> accountMap = new HashMap<>();

    public void save(Account account) {
        accountMap.put(account.getAccountNumber(), account);
    }

    public Account findByAccountNumber(String accountNumber) {
        return accountMap.get(accountNumber);
    }

    public Account findByCustomerId(String customerId) {
        for (Account acc : accountMap.values()) {
            if (acc.getCustomerId().equals(customerId)) {
                return acc;
            }
        }
        return null;
    }

    public void update(Account account) {
        accountMap.put(account.getAccountNumber(), account);
    }
}