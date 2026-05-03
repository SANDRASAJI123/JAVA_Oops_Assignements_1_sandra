
package demosel;

class Engine {

    void engineInfo() {
        System.out.println("Engine: 1.5L Turbo Engine");
    }
}

class Car {

    Engine engine;

    Car(Engine engine) {
        this.engine = engine;
    }

    void showCarInfo() {
        System.out.println("Car has an engine:");
        engine.engineInfo();
    }
}

public class aggregationtk {
    public static void main(String[] args) {

        Engine e = new Engine();

        Car c = new Car(e);

        c.showCarInfo();
    }
}

