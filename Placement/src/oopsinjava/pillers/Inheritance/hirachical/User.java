package oopsinjava.pillers.Inheritance.hirachical;

public class User {
    void role(){
        System.out.println("Genric user.!");
    }
}
class admin extends User{
    @Override
    void role(){
        System.out.println("Admin User");
    }
}
class Guest extends User{
    @Override // @Override is used because we are using same method for different jobs so.
    void role(){
        System.out.println("Guest User");
    }
}
class Demo{
    public static void main(String[] args) {
        User s1 = new User();
        User s2 = new admin();
        User s3 = new Guest();
        s1.role();
        s2.role();
        s3.role();

    }
}
