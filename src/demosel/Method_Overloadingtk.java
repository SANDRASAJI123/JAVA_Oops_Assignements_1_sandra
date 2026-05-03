package demosel;
class Calculator{
    int add(int a , int b){
        return a+b;
    }
    double add(double a , double b){
        return a+b;
    }
}


public class Method_Overloadingtk {
public static void main(String args[]){
    Calculator calc= new Calculator();
    int resl= calc.add(10,30);
    System.out.println("Sum of Integer:"+ resl);
    double resl2= calc.add(10.6,30.7);
    System.out.println("Sum of Double:"+ resl2);

}
}
