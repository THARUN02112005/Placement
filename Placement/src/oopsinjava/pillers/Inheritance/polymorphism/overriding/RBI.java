package oopsinjava.pillers.Inheritance.polymorphism.overriding;

public class RBI {
    double rateOfIntrest(){
        return 6.5;
    }
}
class ICICI extends RBI{
    @Override
    double rateOfIntrest(){
        return 6.7;
    }
}
class HDFC extends RBI {
    @Override
    double rateOfIntrest() {
        return 7.8;
    }
}
class SBI extends RBI {
    @Override
    double rateOfIntrest() {
        return 8.5;
    }
}
class Demo{
    public static void main(String[] args) {
        // reference doesn't  matter only object matters
        RBI r = new RBI();
        RBI i = new ICICI();
        RBI h = new HDFC();
        RBI s = new SBI();
        System.out.println("the rate of ROI as per RBI: "+r.rateOfIntrest()+ "%");
        System.out.println("the rate of ROI as per ICICI: "+i.rateOfIntrest()+ "%");
        System.out.println("the rate of ROI as per HDFC: "+h.rateOfIntrest()+ "%");
        System.out.println("the rate of ROI as per SBI: "+s.rateOfIntrest() +"%");

    }
}
