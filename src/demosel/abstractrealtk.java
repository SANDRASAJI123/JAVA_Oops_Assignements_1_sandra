package demosel;

abstract class Employee1 {

    abstract void calculateSalary();

    void Employee1Details() {
        System.out.println("Employee1 details are common for all Employee1s");
    }
}

class FullTimeEmployee1 extends Employee1 {

    void calculateSalary() {
        int salary = 50000;
        System.out.println("Full Time Employee1 Salary: " + salary);
    }
}

class PartTimeEmployee1 extends Employee1 {

    void calculateSalary() {
        int salary = 20000;
        System.out.println("Part Time Employee1 Salary: " + salary);
    }
}

public class abstractrealtk {
    public static void main(String[] args) {

        Employee1 e1 = new FullTimeEmployee1();
        e1.Employee1Details();
        e1.calculateSalary();

        Employee1 e2 = new PartTimeEmployee1();
        e2.Employee1Details();
        e2.calculateSalary();
    }
}