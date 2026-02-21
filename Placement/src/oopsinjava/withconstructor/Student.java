package oopsinjava.withconstructor;

import java.sql.SQLOutput;

public class Student{
    int USN;
    String name;
    int marks;
    static String college="Sapthagiri College Of Engineering"; // static is used to common words
    //dosent need to give college name every time use ststic to reduce redundency

    Student(int USN, String name, int marks){    //this constructor is used to minimize the code
        this.USN = USN;
        this.name=name;
        this.marks=marks;
    }
    void studentDetails(){
        System.out.println("Name: "+this.name);
        System.out.println("USN: "+this.USN);
        System.out.println("Marks: "+this.marks);
        System.out.println("College: "+college);
    }
    void evaluateMarks(){
        if(marks>=40) {
            System.out.println(name + " passed");
        }else {
            System.out.println(name+" has failed");
        }
    }

    public static void main(String[] args) {
        // object creaction => ClassName obj = new ClassName();
        Student s1 = new Student(410,"Sunil",34);  //Parametrised constructor
        //s1.name = "Tharun";  this is not nessasery beacuse of parametrized constructor
        //s1.marks = 80;  constructor minimize the number code
        //s1.USN = 411;
        Student s2 = new Student(411,"Tharun",80);
        //s2.name = "Deekshi";
        //s2.marks = 35;
        //s2.USN = 402;
        s1.evaluateMarks();
        s2.evaluateMarks();
        s1.studentDetails();
        s2.studentDetails();

    }
}
