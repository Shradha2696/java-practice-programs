package Math;

import java.util.Arrays;

public class MinimumSumofFourDigitNumber {
    public int minimumSum(int num) {
        int[] digits = new int[4];
        for (int i = 0; i < 4; i++) {
            digits[i] = num % 10;
            num /= 10;
        }
        Arrays.sort(digits);
        int minNum1 = digits[0] * 10 + digits[2];
        int minNum2 = digits[1] * 10 + digits[3];
        return minNum1 + minNum2;
    }
    public static void main (String[] args) {
        MinimumSumofFourDigitNumber ms = new MinimumSumofFourDigitNumber();
        int num = 2932;
        int result = ms.minimumSum(num);
        System.out.println("The minimum sum of the four-digit number " + num + " is: " + result);
    }
}
