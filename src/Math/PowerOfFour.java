package Math;

public class PowerOfFour {
    public static void main(String[] args) {
        int n = 16; // Example input
        boolean result = isPowerOfFour(n);
        System.out.println(n + " is a power of four: " + result);
    }

    private static boolean isPowerOfFour(int n) {
        return (n & (n - 1)) == 0
                && n % 3 == 1;
    }
    private static boolean isPowerOfEight(int n) {
        return (n & (n - 1)) == 0
                && n % 7 == 1;
    }
}
