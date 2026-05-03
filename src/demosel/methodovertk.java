package demosel;

class LoanCalculator {

    void calculateLoan(int amount) {
        System.out.println("Loan Amount: " + amount);
    }

    void calculateLoan(int amount, double interestRate) {
        double total = amount + (amount * interestRate / 100);
        System.out.println("Loan Amount: " + amount);
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Total Payable: " + total);
    }
}

public class methodovertk {
    public static void main(String[] args) {

        LoanCalculator lc = new LoanCalculator();

        lc.calculateLoan(50000);
        lc.calculateLoan(50000, 7.5);
    }
}