package oopsinjava.pillers.encapsulation;

public class Student {
    private int USN;
    private String  name;


    // --> Setters and it do not have any return type
    public void setUSN(int USN){
        this.USN=USN;
    }
    public void setName(String name){
        this.name=name;
    }

    // --> getters retrive attributes
    public int getUSN(){
        return this.USN;
    }

    public String getName(){
        return this.name;
    }
}
