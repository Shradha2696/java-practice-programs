package TWOPOINTER;

import java.util.HashMap;
import java.util.HashSet;

public class FindIfNHasDouble {
    public boolean checkIfExist(int[] arr) {
       /* HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            if (set.contains(num * 2) || (num % 2 == 0 && set.contains(num / 2))) {
                return true;
            }
            set.add(num);
        }
        return false;*/
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            if (map.containsKey(num)) {
                return true;
            } else {
                map.put(num * 2, num);
                if (num % 2 == 0) {
                    map.put(num / 2, num);
                }
            }
        }
        return false;
    }
    //will this fail for zer
    //why num%2==0? Because we want to check
    // if the number is even before checking
    // if its half exists in the set.
    // If a number is odd,
    // it cannot have an integer half, so we only check for the half if the number is even.
    public static void main(String[] args) {
        FindIfNHasDouble obj = new FindIfNHasDouble();
        int[] arr = {0,7,0,15,11};
        boolean result = obj.checkIfExist(arr);
        System.out.println("Does the array contain a number and its double? " + result);
    }
}
