package Math;

import java.util.Arrays;

public class GCDOfFibPos {
    public static void main(String[] args) {
        int[] arr = {3,6}; // Example input
        int gcd = gcdOfFibonacciPositions(arr);
        System.out.println("GCD of Fibonacci numbers at positions is: " + gcd);
    }

    private static int gcdOfFibonacciPositions(int[] arr) {
        int[]fibArray=fib(arr);
        int ans=0;
     for(int ele :arr){
         ans=gcd(ans,fibArray[ele-1]);

      }
       return ans;// Assuming we need the first 10 Fibonacci numbers
    }

    private static int gcd(int ans, int i) {
        while (i != 0) {
            int rem= ans%i;
            ans=i;
            i=rem;
        }
        return ans;
    }

    private static int[] fib(int[] arr) {
        int max= Arrays.stream(arr).max().orElse(1);
        int[] fib = new int[max];
        fib[0] = 1;
        if (max > 1) {
            fib[1] = 1;
        }
        for (int i = 2; i < max; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }
        return fib;
    }
}
