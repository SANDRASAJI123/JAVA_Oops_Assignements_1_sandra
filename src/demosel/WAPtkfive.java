package demosel;

class School {

    String name;

    School() {
        System.out.println("School Name: ABC School");
    }

    void location() {
        System.out.println("This School is based out of Kolkata");
    }
}

public class WAPtkfive {
    public static void main(String[] args) {

        School s = new School();

        s.location();
    }
}