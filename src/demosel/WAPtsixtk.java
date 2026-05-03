package demosel;

class Schoolt {

    String name;
    String address;
    int strength;

    Schoolt(String name, String address) {
        this.name = name;
        this.address = address;
    }

    Schoolt(String name, String address, int strength) {
        this.name = name;
        this.address = address;
        this.strength = strength;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Strength: " + strength);
        System.out.println("----------------------");
    }
}

public class WAPtsixtk {
    public static void main(String[] args) {

        Schoolt s1 = new Schoolt("ABC Schoolt", "Kolkata");

        Schoolt s2 = new Schoolt("XYZ Schoolt", "Delhi", 500);

        s1.display();
        s2.display();
    }
}