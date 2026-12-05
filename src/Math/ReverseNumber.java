package Math;

public class ReverseNumber {

    public int reverse(int x) {
        int ans = 0, temp = x, ld = 0;
        if (x < 0) x = x * -1;

        while (x != 0) {
            ld = x % 10;
            // Check for overflow before updating ans
            if (ans > (Integer.MAX_VALUE - ld) / 10) {
                return 0;
            }
            ans = ans * 10 + ld;
            x = x / 10;
        }
        if (temp < 0) {
            ans = ans * -1;
        }
        return ans;
    }


    public static void main(String[] args) {
        ReverseNumber rn = new ReverseNumber();
        int number = 1534236469;
        int reversedNumber = rn.reverse(number);
        System.out.println("The reverse of " + number + " is: " + reversedNumber);
    }
}

