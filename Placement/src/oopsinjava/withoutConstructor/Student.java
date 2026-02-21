package oopsinjava.withoutConstructor;

public class Student {
    int USN;
    String name;
    int marks;
    void evaluateMarks(){
        if(marks>=40) {
            System.out.println(name + " passed");
        }else {
            System.out.println(name+" has failed");
        }
    }

    public static void main(String[] args) {
        // object creaction => ClassName obj = new ClassName();
        Student s1 = new Student();
        s1.name = "Tharun";
        s1.marks = 80;
        s1.USN = 411;
        Student s2 = new Student();
        s2.name = "Deekshi";
        s2.marks = 35;
        s2.USN = 402;
        s1.evaluateMarks();
        s2.evaluateMarks();

    }
}
