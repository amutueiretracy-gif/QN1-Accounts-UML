
package qn1.accounts;

public class TestAccounts {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount("SA001", 1000, 0.05);
        CurrentAccount ca = new CurrentAccount("CA001", 500, 300);

        sa.deposit(500);
        sa.withdraw(200);
        sa.addInterest();

        ca.withdraw(700);

        Customer customer = new Customer("C001", "Tracy");
        customer.addAccount(sa);
        customer.addAccount(ca);

        System.out.println(sa.generateStatement());
        System.out.println(ca.generateStatement());
        System.out.println("Total worth: " + customer.totalWorth());
    }
}