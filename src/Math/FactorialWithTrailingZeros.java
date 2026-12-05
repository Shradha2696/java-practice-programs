package Math;

public class FactorialWithTrailingZeros {
    public int trailingZeroes(int n) {
        int count = 0;
        for (int i = 5; n / i >= 1; i *= 5) {// Count factors of 5 in n!
            count += n / i;// Count how many multiples of 5, 25, 125, etc. are in n
        }
        return count;
    }
    public static void main(String[] args) {
        FactorialWithTrailingZeros fwtz = new FactorialWithTrailingZeros();
        int n = 100;
        int result = fwtz.trailingZeroes(n);
        System.out.println("The number of trailing zeros in " + n + "! is: " + result);
    }
}
