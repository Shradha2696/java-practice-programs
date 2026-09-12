package STRING_TWO_POINTER;

public class ValidPalindromeII {
    public static void main(String[] args) {
        String s = "abcca";
        boolean result = validPalindrome(s);
        System.out.println("Is the string a valid palindrome after at most one deletion? " + result);
    }

    private static boolean validPalindrome(String s) {
        int left=0, right=s.length()-1, count=0;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {// If characters don't match, we can skip either the left or right character
                return isvalidPalindrome(s, left + 1, right)// Check by skipping the left character
                        || isvalidPalindrome(s, left, right - 1);// Check by skipping the right character
            }
            left++;
            right--;
        }
        return true;
    }

    private static boolean isvalidPalindrome(String s, int i, int right) {
        int left = i;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
//complexity analysis
// Time Complexity: O(n), where n is the length of the string.
// In the worst case, we might need to check all characters in the string.
