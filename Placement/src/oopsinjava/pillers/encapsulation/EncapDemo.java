package oopsinjava.pillers.encapsulation;

public class EncapDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("Tharun");
        s1.setUSN(411);
        System.out.println(s1.getName());
        System.out.println(s1.getUSN());
    }
}
