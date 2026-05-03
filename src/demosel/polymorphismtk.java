package demosel;


class Shape {
    void area() {
        System.out.println("Calculating area of shape");
    }
}

class Rectangle extends Shape {
    double length = 10;
    double width = 5;

    void area() {
        System.out.println("Area of Rectangle: " + (length * width));
    }
}
class Circle extends Shape {
    double radius = 7;

    void area() {
        System.out.println("Area of Circle: " + (3.14 * radius * radius));
    }
}

// Main class
public class polymorphismtk {
    public static void main(String[] args) {

        Shape s;

        // Rectangle object
        s = new Rectangle();
        s.area();

        // Circle object
        s = new Circle();
        s.area();
    }
}