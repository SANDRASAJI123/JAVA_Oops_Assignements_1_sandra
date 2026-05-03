package demosel;

class Mall {

    Mall() {
        System.out.println("Welcome to the Mall");
    }

    Mall(String name) {
        this();
        System.out.println("Mall Name: " + name);
    }
}

public class constructorchaintk {
    public static void main(String[] args) {

        Mall m = new Mall("City Mall");
    }
}