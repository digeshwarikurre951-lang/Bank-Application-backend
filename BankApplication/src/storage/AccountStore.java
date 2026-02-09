package storage;

import domain.Account;
import java.util.HashMap;
import java.util.Map;

public class AccountStore {

    private final Map<String, Account> accountMap = new HashMap<>();

    public void save(Account account) {
        accountMap.put(account.getAccountNumber(), account);
    }

    public Account findByAccountNumber(String accountNumber) {
        return accountMap.get(accountNumber);
    }

    public void update(Account account) {
        accountMap.put(account.getAccountNumber(), account);
    }
}