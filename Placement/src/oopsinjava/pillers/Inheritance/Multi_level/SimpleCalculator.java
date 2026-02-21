package oopsinjava.pillers.Inheritance.Multi_level;

public class SimpleCalculator {
    void add(int a, int b){
        System.out.println(a+b);
    }
}
class AdvancedCalculator extends SimpleCalculator{
    void substract(int a, int b){
        System.out.println(a-b);
    }
}
class SuperCalculator extends AdvancedCalculator{
    void multiply(int a, int b){
        System.out.println(a*b);
    }
    void division(int a, int b){
        System.out.println(a/b);
    }

}
class Calculator{
    public static void main(String[] args) {
        SimpleCalculator s1 = new SimpleCalculator();
        System.out.println("======================");
        s1.add(10,20);
        System.out.println("======================");
        AdvancedCalculator s2 = new AdvancedCalculator();
        s2.add(14,15);
        s2.substract(17,7);
        System.out.println("======================");
        SuperCalculator s3 = new SuperCalculator();
        s3.add(25,25);
        s3.substract(25,5);
        s3.multiply(10,10);
        s3.division(100,25);
    }
}
