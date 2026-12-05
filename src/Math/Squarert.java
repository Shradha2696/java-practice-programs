package Math;

public class Squarert {
    public int mySqrt(int x) {
        // Use binary search and handle the edge case x = 1 explicitly.
        if (x < 2) return x;

        int left = 2;
        int right = x / 2;// The square root of x is always less than or equal to x/2 for x >= 2.

        while (left <= right) {
            int mid = left + (right - left) / 2;
            long square = (long) mid * mid;

            if (square == x) {
                return mid;
            }
            if (square < x) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return right;
    }

    public static void main(String[] args) {
        Squarert sr = new Squarert();
        int number =1;
        int sqrtNumber = sr.mySqrt(number);
        System.out.println("The square root of " + number + " is: " + sqrtNumber);
    }
}
