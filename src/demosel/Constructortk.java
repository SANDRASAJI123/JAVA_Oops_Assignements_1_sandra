package demosel;

class Product {
    int productId;
    String productName;
    double price;

    Product() {
 System.out.println("Product Created.");
    }
    Product(int id, String name, double amt){
        this.productId=id;
        this.productName=name;
        this.price=amt;
    }
    void displayProduct(){
        System.out.println("Product ID: " + productId);
        System.out.println("Product name: "+productName);
        System.out.println("Product price : " + price);
    }
}

public class Constructortk {
public static void main(String args[]){
    Product p1= new Product();
    Product p2=new Product(101,"Sanam",500.5);
    p2.displayProduct();
}
}
