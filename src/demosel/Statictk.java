package demosel;
class Studentnew {

    static String collegeName = "ABC Engineering College";

    String name;
    int rollNo;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("College: " + collegeName);
        System.out.println("----------------------");
    }
}

public class Statictk {
    public static void main(String[] args) {

        Studentnew s1 = new Studentnew();
        s1.name = "Arun";
        s1.rollNo = 101;

        Studentnew s2 = new Studentnew();
        s2.name = "Kiran";
        s2.rollNo = 102;

        s1.display();
        s2.display();
    }
}