package demosel;

class Account {

    private String accountHolderName;
    private double balance;

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Warning: Balance cannot be negative");
        } else {
            this.balance = balance;
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class Encaptksec {
    public static void main(String[] args) {

        Account acc = new Account();

        acc.setAccountHolderName("Arun");
        acc.setBalance(3000);

        System.out.println("Account Holder: " + acc.getAccountHolderName());
        System.out.println("Balance: " + acc.getBalance());

        acc.setBalance(-500);
    }
}