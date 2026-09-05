package STRING_SLIDING_WINDOW;

import java.util.*;

public class LongestSubStringWithoutRepeatingCharacters {
    /*Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.*/

    public static int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int ans = 0;
        int left = 0;
        HashSet<Character> frequency = new HashSet<>();
        for (int right = 0; right < n; right++) {
            while (frequency.contains(s.charAt(right))) {
                frequency.remove(s.charAt(left));
                left++;
            }
            frequency.add(s.charAt(right));
            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }

    public static void main(String[] args) {
        String s = "abcabcbb";
        int length = lengthOfLongestSubstring(s);
        System.out.println("The length of the longest substring without repeating characters is: " + length);
    }
}
