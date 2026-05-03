package demosel;

class Device {
    void start() {
        System.out.println("Device started");
    }
}

class Mobile extends Device {
    void calling() {
        System.out.println("Mobile calling");
    }
}

class SmartPhone extends Mobile {
    void internet() {
        System.out.println("Internet enabled");
    }
}

public class Multilevtk {
    public static void main(String[] args) {

        SmartPhone sp = new SmartPhone();

        sp.start();
        sp.calling();
        sp.internet();
    }
}