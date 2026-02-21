package oopsinjava.pillers.Inheritance.Single_level;

public class Person {
    String name;
    Person(String name){
        this.name = name;
    }

}
class Student extends Person{ // use extends key word to access the parent class property
    int rollNo;
    Student(int rollNo, String name){
        super(name);
        this.rollNo = rollNo;// super keyword to access the parent class variable
    }
    void Display(){
        System.out.println(rollNo + " " + name);
    }

    public static void main(String[] args) {
        Student s = new Student(400 , "Tharun");
        s.Display();
    }
}
/*
points to remember
Super.somethings -> variables or method from parent class
super() ->parent class constructor
X super. -> Don't use constructor
 */