package demosel;

class Employee {

    private int empId;
    private String empName;
    private double salary;


    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }


    public void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Salary: " + salary);
    }
}

public class Encapsulationtk1 {
    public static void main(String[] args) {
        // Create an object of Employee
        Employee emp = new Employee();

        // Assigning values using setters
        emp.setEmpId(501);
        emp.setEmpName("John Doe");
        emp.setSalary(85000.50);

        // Displaying details
        emp.displayDetails();
    }
}