package Searching;

public class nthMagicalNumber {
    private  static int nthMagicalNumber(int n, int a, int b) {
        while(n > 0) {
            if (n % a == 0) {
                n /= 2;
            } else {
                n = (n - 1) / 2;
            }
        }
        return 0; // Placeholder implementation
    }
    public static void main(String[] args) {
        int n = 5; // Example value for n
        int a = 2; // Example value for a
        int b = 3; // Example value for b
        int result = nthMagicalNumber(n, a, b);
        System.out.println("The " + n + "th magical number is: " + result);
    }
}
