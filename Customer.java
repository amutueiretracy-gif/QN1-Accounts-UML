package qn1.accounts;

import java.util.ArrayList;

public class Customer {
    private String customerId;
    private String name;
    private ArrayList<Account> accounts;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public double totalWorth() {
        double total = 0;
        for (Account account : accounts) {
            total += account.getBalance();
        }
        return total;
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }
}