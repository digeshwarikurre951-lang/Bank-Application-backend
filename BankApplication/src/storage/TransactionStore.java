package storage;

import domain.Transaction;
import java.util.ArrayList;
import java.util.List;

public class TransactionStore {

    private final List<Transaction> transactions = new ArrayList<>();

    public void save(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> findByAccountNumber(String accountNumber) {

        List<Transaction> result = new ArrayList<>();

        for (Transaction t : transactions) {
            if (t.getAccountNumber().equals(accountNumber)) {
                result.add(t);
            }
        }
        return result;
    }
}