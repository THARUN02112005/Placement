package oopsinjava.pillers.Inheritance.polymorphism.overriding;

public class Animals {
    void Sound(){
        System.out.println("animals Sounds :");

    }
    void eat(){
        System.out.println("animals drink water");
    }
}
class dog extends Animals {
    @Override
    void Sound(){
        System.out.println("Dogs barks ! :");

    }
}
class puppy extends dog{
    @Override
    void eat(){
        super.eat();
        System.out.println("puppy eat");
    }
}
class Main{
    public static void main(String[] args) {
        Animals a= new Animals();
        Animals b = new dog();
        Animals c = new puppy();
        a.Sound();
        a.eat();
        b.Sound();
        b.eat();c.Sound();c.eat();
    }
}

