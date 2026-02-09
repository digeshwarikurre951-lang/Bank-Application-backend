package domain;

public class Account {

	private String accountNumber;
	private String customerId;
	private double balance;
	private AccountStatus status;

	public Account(String accountNumber, String customerId, double balance, AccountStatus status) {
		this.accountNumber = accountNumber;
		this.customerId = customerId;
		this.balance = balance;
		this.status = status;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public String getCustomerId() {
		return customerId;
	}

	public double getBalance() {
		return balance;
	}

	public AccountStatus getStatus() {
		return status;
	}

	public void deposit(double amount) {
		this.balance += amount;
	}

	public void withdraw(double amount) {
		this.balance -= amount;
	}

	public void setStatus(AccountStatus status) {
		this.status = status;
	}
}