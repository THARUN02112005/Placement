package oopsinjava.innerclasses.memberinnerclass;

public class Outer {
    private  int x = 10;
    class Inner{
        void Display(){
            System.out.println("the value of x is: " + x);
        }
    }

    public static void main(String[] args) {
        Outer out = new Outer();
        // OuterClass.InnerClass in_obj= out_obj.new InnerClass()
        Outer.Inner in = out.new Inner();
        in.Display();
    }
}
