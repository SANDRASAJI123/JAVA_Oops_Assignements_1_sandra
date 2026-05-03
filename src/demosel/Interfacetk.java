package demosel;

interface Payment{
    void makePayment();
}
class UPI implements Payment{
    public void makePayment(){
        System.out.println("Payment done using UPI");
    }
}
class Creditcard implements Payment{
    public void makePayment(){
        System.out.println("Payment done using creditcard");
    }
}

public class Interfacetk {
    public static void main(String args[]){
        Payment p1= new UPI();
        p1.makePayment();
        Payment p2 = new Creditcard();
        p2.makePayment();
    }
}

