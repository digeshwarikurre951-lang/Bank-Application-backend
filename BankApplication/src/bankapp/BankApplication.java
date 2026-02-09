package bankapp;

import domain.Account;
import domain.Customer;
import exception.AuthExc;
import exception.BusinessExc;
import repository.AccountRepository;
import repository.CustomerRepository;
import repository.TransactionRepository;
import service.AuthService;
import service.BankService;
import service.TransactionService;

import java.util.Scanner;


public class BankApplication {

    public static void main(String[] args) {

        CustomerRepository customerRepo = new CustomerRepository();
        AccountRepository accountRepo = new AccountRepository();
        TransactionRepository txnRepo = new TransactionRepository();

        AuthService authService = new AuthService(customerRepo);
        BankService bankService = new BankService(accountRepo, customerRepo);
        TransactionService txnService = new TransactionService(accountRepo, txnRepo);

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Welcome to Our Bank App");
            System.out.print("Enter Customer ID: ");
            String customerId = sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            Customer c = new Customer(customerId, name, email, password);
            authService.register(c);

            Account acc = bankService.openAccount(customerId);
            System.out.println("Account created with Account Number: " + acc.getAccountNumber());

            System.out.println("=== Customer Login ===");
            boolean loggedIn = false;
            while (!loggedIn) {
                System.out.print("Enter Email: ");
                String loginEmail = sc.nextLine();
                System.out.print("Enter Password: ");
                String loginPass = sc.nextLine();

                try {
                    authService.login(loginEmail, loginPass);
                    loggedIn = true;
                    System.out.println("Login Successful! Welcome, " + name);
                } catch (AuthExc e) {
                    System.out.println("Auth Error: " + e.getMessage() + ". Try again.");
                }
            }

            boolean exit = false;
            while (!exit) {
                System.out.println("\n=== Select Operation ===");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                try {
                    switch (choice) {
                        case 1:
                            System.out.print("Enter amount to deposit: ");
                            double depositAmount = sc.nextDouble();
                            sc.nextLine();
                            txnService.deposit(acc.getAccountNumber(), depositAmount);
                            break;
                        case 2:
                            System.out.print("Enter amount to withdraw: ");
                            double withdrawAmount = sc.nextDouble();
                            sc.nextLine();
                            txnService.withdraw(acc.getAccountNumber(), withdrawAmount);
                            break;
                        case 3:
                            double balance = bankService.getAccountDetails(acc.getAccountNumber()).getBalance();
                            System.out.println("Current Balance: " + balance);
                            break;
                        case 4:
                            exit = true;
                            System.out.println("Thank you for using our App! \nHave a Good Day");
                            break;
                        default:
                            System.out.println("Invalid choice! Please select again.");
                    }
                } catch (BusinessExc e) {
                    System.out.println("Bank Error: " + e.getMessage());
                }
            }

        } catch (BusinessExc e) {
            System.out.println("Bank Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}