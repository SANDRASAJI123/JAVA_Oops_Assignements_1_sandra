package demosel;
abstract class Animal{
    abstract void sound();
}

class Dog extends Animal{

    void sound() {
        System.out.println("Dog barks");
    }
}
class cat extends Animal{

    void sound() {
        System.out.println("cat meaows");
    }
}
public class Abstracttk {
public static void main(String args[]){
    Animal a1= new Dog();
    Animal a2= new cat();
    a1.sound();
    a2.sound();
}
}
