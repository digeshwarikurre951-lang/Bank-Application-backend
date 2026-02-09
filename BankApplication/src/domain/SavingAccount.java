package domain;

public class SavingAccount extends Account {

    private final double interestRate;

    public SavingAccount(String accountNumber,
                          String customerId,
                          double balance,
                          AccountStatus status,
                          double interestRate) {

        super(accountNumber, customerId, balance, status);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }
}