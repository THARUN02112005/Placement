package oopsinjava.thiskeywordexample;

public class ThisDemo {
    int x;
    void change(int x){
        this.x = x; // the compiler is confused of which x so use this key word to store the x

    }
    void display(){
        System.out.println("This is value of i is: "+ x );
    }

    public static void main(String[] args) {
        ThisDemo d = new ThisDemo();
        d.change(40);
        d.display();
    }
}
