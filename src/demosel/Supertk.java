package demosel;

class Person{
    Person(){
        System.out.println("Person Created");
    }}
    class Student extends Person{
        Student(){
            super();
            System.out.println("Student created");
        }

    }


public class Supertk {
    public static void main(String args[]){
        Student st= new Student();
    }
}
