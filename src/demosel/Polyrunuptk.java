package demosel;

class Camera {

    void capture() {
        System.out.println("Camera capturing image");
    }
}

class DSLCamera extends Camera {

    void capture() {
        System.out.println("DSLCamera capturing high-quality image");
    }
}

public class Polyrunuptk {
    public static void main(String[] args) {

        Camera c;

        c = new DSLCamera();
        c.capture();
    }
}