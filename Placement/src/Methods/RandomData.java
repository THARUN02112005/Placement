package Methods;

public class RandomData {
    static int fibnaci(int n){
        if(n<=1){
            return n;


        }return fibnaci(n-1)+fibnaci(n-2);
    }
    public static void main(String[] args) {
        int [] arr ={1, 2, 3, 4 ,5};
        for(int  x : arr){
            System.out.println(x + "  ");
        }
        System.out.println();
        for(Object o : arr){
            System.out.println(o+" ");
        }
        System.out.println("  ");
        System.out.println(fibnaci(8));

        String str ="123";
        int num= Integer.parseInt(str);
        System.out.println(num*2);
        String s2 = Integer.toString(num);
        System.out.println(s2+"abc");

    }
}
