package oopsinjava.copyObjects;

public class Employee {
    int id;
    String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
    void display(){
        System.out.println("id: "+id+" "+"name: "+name);
    }

    static Employee copy(Employee e){
        return new Employee(e.id, e.name);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(101,"Tharun");
        Employee e2 = Employee.copy(e1);
        //Employee 3 = e2;  // not recommended! can lead to errors!
        e2.display();
    }
    static {
        System.out.println("system loading ....."); // this will executes first than rest of the codes
        System.out.println("gathering data....");
    }

}
