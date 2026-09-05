package STRING_SLIDING_WINDOW;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithKDistincCharaters {
    public static void main(String[] args) {
        //String s = "eceba";int k = 2;
        //String s = "aaaa";int k = 2;
       // String s = "aabacbebebe";int k = 3;
        String s = "aabaaab";int k = 2;
        int length = lengthOfLongestSubstringKDistinct(s, k);
        System.out.println("The length of the longest substring with at most " + k + " distinct characters is: " + length);
    }

    private static int lengthOfLongestSubstringKDistinct(String s, int k) {

        int left = 0;
        int count = 0;
        Map<Character, Integer> frequency = new HashMap<>();
        for (int right = 0; right < s.length(); right++) {
            frequency.put(s.charAt(right), frequency.getOrDefault(s.charAt(right), 0) + 1);
            while (frequency.size() > k) {
                frequency.put(s.charAt(left), frequency.get(s.charAt(left)) - 1);

            if (frequency.get(s.charAt(left)) == 0) {
                frequency.remove(s.charAt(left));
            }
            left++;

        }
            count = Math.max(count, right - left + 1);

    }
        if (frequency.size()<k) return -1;

    return count;
    }
}
