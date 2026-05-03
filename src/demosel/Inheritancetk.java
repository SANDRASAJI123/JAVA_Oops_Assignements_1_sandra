package demosel;

class Vehicle{
    void fuelType(){
        System.out.println("Runs on fuel");
    }
}
class ElectricCar extends Vehicle{
    @Override
    void fuelType(){
        System.out.println("Runs on electricity");
    }
}

public class Inheritancetk {
public static void main(String args[]){
    Vehicle v = new Vehicle();
    ElectricCar e= new ElectricCar();
    v.fuelType();
    e.fuelType();
    }
}
