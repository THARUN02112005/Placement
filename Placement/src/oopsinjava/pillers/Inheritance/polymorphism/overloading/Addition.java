package oopsinjava.pillers.Inheritance.polymorphism.overloading;

public class Addition {
    static void add(int a, int b, int c){ // to change the number of parameter or change return type of parameter
        System.out.println(a+b+c);
    }
    static void add(int a, int b){
        System.out.println("integer");
        System.out.println(a+b);

    }

    static void add(float a, float b){
        System.out.println("float");
        System.out.println(a + b);
    }
    static void add(double a, double b){
        System.out.println("double");
        System.out.println(a+b);
    }

    public static void main(String[] args) {
        add(10,20);
        add(4.1,5.7);
        add(14.1 , 8.0);
        add(10 , 40 , 20 );

    }
}
