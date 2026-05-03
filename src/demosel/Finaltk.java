package demosel;


class Bank {

    // final variable
    final String IFSC = "HDFC0001234";

    // final method
    final void showIFSC() {
        System.out.println("IFSC Code: " + IFSC);
    }
}


class HDFCBank extends Bank {

}


public class Finaltk {
    public static void main(String[] args) {

        Bank b = new Bank();
        b.showIFSC();

        HDFCBank h = new HDFCBank();
        h.showIFSC();
    }
}