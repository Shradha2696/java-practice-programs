package Math;

import java.util.Scanner;

public class Fibbonacci {
    public int fib(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }

        int a = 0;
        int b = 1;
        for (int i = 2; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    public static void main(String[] args) {
        Fibbonacci fib = new Fibbonacci();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        int result = fib.fib(n);
        System.out.println("The " + n + "th Fibonacci number is: " + result);
    }
}
