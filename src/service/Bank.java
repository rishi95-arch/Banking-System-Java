package service;

import java.util.ArrayList;
import java.util.List;
import model.Account;

public class Bank {
    private List<Account> accounts;
    private int nextAccountNumber;

    public Bank() {
        accounts = new ArrayList<>();
        nextAccountNumber = 1001;
    }

    public Account createAccount(String accountHolderName) {
        Account account = new Account(nextAccountNumber, accountHolderName);
        accounts.add(account);
        nextAccountNumber++;
        return account;
    }

    public Account findAccount(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }

    public void depositMoney(int accountNumber, double amount) {
        Account account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
        } else {
            account.deposit(amount);
        }
    }

    public void withdrawMoney(int accountNumber, double amount) {
        Account account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
        } else {
            account.withdraw(amount);
        }
    }

    public void checkBalance(int accountNumber) {
        Account account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
        } else {
            account.displayBalance();
        }
    }
}
