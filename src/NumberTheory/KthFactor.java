package NumberTheory;

import java.util.Arrays;
import java.util.Collections;

public class KthFactor {
    public int kthFactor(int n, int k) {
        int[] arr = new int[n];
        int index = 0;
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                arr[index] = i;
                index++;
                // check if i is not the square root of n to avoid adding the same factor twice
                if (i * i != n) {
                    arr[index] = n / i;
                    index++;

            }
        }
       //this means that we are excluding 0 and sorting only the elements from 0 to index-1
        Arrays.sort(arr, 0, index);

        if (k < 1 || k > index) {
            return -1;
        }
}       return arr[k - 1];
    }   public static void main(String[] args) {
        KthFactor kf = new KthFactor();
        int n = 36;
        int k = 2;
        int result = kf.kthFactor(n, k);
        System.out.println("The " + k + "th factor of " + n + " is: " + result);
    }
}   //complexity of this code is O(sqrt(n)) for finding the factors
    // and O(m log m) for sorting the factors,
    // where m is the number of factors found.
    //total time complexity is O(sqrt(n) + m log m)
    // The space complexity is O(m) for storing the factors in an array.


















































