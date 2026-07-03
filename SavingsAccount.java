
package qn1.accounts;

public class SavingsAccount extends Account {
    private final double interestRate;

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && balance - amount >= 0) {
            balance -= amount;
        }
    }

    public void addInterest() {
        balance += balance * interestRate;
    }
}