package Math;



class LeastNoOfTrailingZeros {
    static long findSmallest(long n) {
        long low = 0;
        long high = 5L * n;// The maximum number of trailing zeros in n! is 5n, so we can set the upper bound to 5n
        // because the number of trailing zeros in n! is at most n/5 + n/25 + n/125 + ... which is less than or equal to n/5 + n/25 + n/125 + ... < n/5 + n/25 + n/125 + ... < 5n. Therefore, we can set the upper bound to 5n.

        while (low < high) {
            long mid = low + (high - low) / 2;

            if (countZeros(mid) >= n) {
                // mid works, but a smaller number might also work.
                high = mid;
            } else {
                // mid and all smaller numbers have too few zeros.
                low = mid + 1;
            }
        }

        return low;
    }

    static long countZeros(long m) {
        long count = 0;

        while (m >= 5) {
            m /= 5;// Count the number of multiples of 5, 25, 125, etc. in m
            count += m;// Count how many factors of 5 are in m
        }

        return count;
    }
    public static void main(String[] args) {
        long n = 2;
        long result = findSmallest(n);
        System.out.println("The least number of trailing zeros in " + n + "! is: " + result);

    }
}

