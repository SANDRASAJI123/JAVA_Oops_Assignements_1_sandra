package demosel;

class Shape1 {

    int length;

    void square() {
        System.out.println("Area of Square: " + (length * length));
    }

    void rectangle(int width) {
        System.out.println("Area of Rectangle: " + (length * width));
    }

    void circle() {
        double area = 3.14 * length * length;
        System.out.println("Area of Circle: " + area);
    }
}

public class WAMtfourtk {
    public static void main(String[] args) {

        Shape1 s = new Shape1();

        s.length = 5;

        s.square();
        s.rectangle(10);
        s.circle();
    }
}