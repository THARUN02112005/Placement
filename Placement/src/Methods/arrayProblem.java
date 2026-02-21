package Methods;

public class arrayProblem {
        static void findTowUnique () {
            int[] arr = {1, 2, 3, 5, 1, 2};
            int n1 = 0;
            int n2 = 0;
            int xorAll = 0;
            for (int i = 0; i < arr.length; i++) {
                xorAll ^= arr[i];
            }
            int rsb = xorAll & -xorAll;
            for (int i = 0; i < arr.length; i++) {
                if ((arr[i] & rsb) != 0) {
                    n1 ^= arr[i];
                } else {
                    n2 ^= arr[i];
                }

            }
            System.out.println("N1=" + n1 + ", N2=" + n2);


        }

    public static void main(String[] args) {
        findTowUnique();
    }
    }

