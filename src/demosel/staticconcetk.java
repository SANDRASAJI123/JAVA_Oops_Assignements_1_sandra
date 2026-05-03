package demosel;

class University {

    static String country = "India";

    String universityName;

    void display() {
        System.out.println("University Name: " + universityName);
        System.out.println("Country: " + country);
        System.out.println("----------------------");
    }
}

public class staticconcetk {
    public static void main(String[] args) {

        University u1 = new University();
        u1.universityName = "IIT Delhi";

        University u2 = new University();
        u2.universityName = "IIT Bombay";

        u1.display();
        u2.display();
    }
}