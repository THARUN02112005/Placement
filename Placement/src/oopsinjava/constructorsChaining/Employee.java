package oopsinjava.constructorsChaining;

public class Employee {
    int id;
    String name;
    double salary;
    static  String company= "TCS";
    Employee(){
        this(1, "Not Assigned", 0.0);
    }
    public Employee(int id, String name){
        this(id, name, 30000);
    }
    public Employee(int id, String name, double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    void display(){
        System.out.println(id + " "+ name +" "+ salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee(202,"Tharun");
        Employee e3 = new Employee(211,"deekshi",40000);
        e1.display();
        e2.display();
        e3.display();
    }
}
