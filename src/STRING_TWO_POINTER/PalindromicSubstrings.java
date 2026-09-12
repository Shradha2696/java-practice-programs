package STRING_TWO_POINTER;

public class PalindromicSubstrings {
    public static void main(String[] args) {
        String s = "abc";
        int count = countSubstrings(s);
        System.out.println("The number of palindromic substrings is: " + count);
    }

    private static int countSubstrings(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            count += expandAroundCenter(s, i, i); // odd length palindromes
            count += expandAroundCenter(s, i, i + 1); // even length palindromes
        }
        return count;
    }

    private static int expandAroundCenter(String s, int left, int right) {
        int count = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }
}
