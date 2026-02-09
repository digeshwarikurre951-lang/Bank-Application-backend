package service;

import domain.*;
import exception.BusinessExc;
import repository.AccountRepository;
import repository.TransactionRepository;

import java.time.LocalDateTime;

public class TransactionService {

    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;

  
    public TransactionService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public void deposit(String accountNumber, double amount) throws BusinessExc {
        if (accountNumber == null || accountNumber.isEmpty()) {
            throw new BusinessExc("Account number cannot be null or empty");
        }

        if (amount <= 0) {
            throw new BusinessExc("Invalid deposit amount");
        }

        Account account = accountRepository.findByAccountNumber(accountNumber);
        if (account == null) throw new BusinessExc("Account not found");
        if (account.getStatus() != AccountStatus.ACTIVE) throw new BusinessExc("Account not active");

        account.deposit(amount);
        accountRepository.update(account);

        Transaction tx = new Transaction(generateTxnId(), accountNumber, TransactionType.DEPOSIT, amount,
                LocalDateTime.now());
        transactionRepository.save(tx);

        System.out.println("Deposited " + amount + " into account: " + accountNumber);
    }

    public void withdraw(String accountNumber, double amount) throws BusinessExc {
        if (accountNumber == null || accountNumber.isEmpty()) {
            throw new BusinessExc("Account number cannot be null or empty");
        }

        if (amount <= 0) {
            throw new BusinessExc("Invalid withdraw amount");
        }

        Account account = accountRepository.findByAccountNumber(accountNumber);
        if (account == null) throw new BusinessExc("Account not found");
        if (account.getStatus() != AccountStatus.ACTIVE) throw new BusinessExc("Account not active");
        if (account.getBalance() < amount) throw new BusinessExc("Insufficient balance");

        account.withdraw(amount);
        accountRepository.update(account);

        Transaction tx = new Transaction(generateTxnId(), accountNumber, TransactionType.WITHDRAW, amount,
                LocalDateTime.now());
        transactionRepository.save(tx);

        System.out.println("Withdrew " + amount + " from account: " + accountNumber);
    }

    public void transfer(String fromAcc, String toAcc, double amount) throws BusinessExc {
        if (fromAcc == null || toAcc == null || fromAcc.isEmpty() || toAcc.isEmpty()) {
            throw new BusinessExc("Account numbers cannot be null or empty");
        }

        if (fromAcc.equals(toAcc)) {
            throw new BusinessExc("Cannot transfer to same account");
        }

        if (amount <= 0) {
            throw new BusinessExc("Invalid transfer amount");
        }

        Account sender = accountRepository.findByAccountNumber(fromAcc);
        Account receiver = accountRepository.findByAccountNumber(toAcc);

        if (sender == null || receiver == null) {
            throw new BusinessExc("One or both accounts not found");
        }

        if (sender.getStatus() != AccountStatus.ACTIVE || receiver.getStatus() != AccountStatus.ACTIVE) {
            throw new BusinessExc("One or both accounts not active");
        }

        if (sender.getBalance() < amount) {
            throw new BusinessExc("Insufficient balance in sender account");
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        accountRepository.update(sender);
        accountRepository.update(receiver);

        Transaction outTx = new Transaction(generateTxnId(), fromAcc, TransactionType.TRANSFER, amount, LocalDateTime.now());
        Transaction inTx = new Transaction(generateTxnId(), toAcc, TransactionType.TRANSFER, amount, LocalDateTime.now());

        transactionRepository.save(outTx);
        transactionRepository.save(inTx);

        System.out.println("Transferred " + amount + " from " + fromAcc + " to " + toAcc);
    }

    private String generateTxnId() {
        return "TXN" + System.currentTimeMillis();
    }
}