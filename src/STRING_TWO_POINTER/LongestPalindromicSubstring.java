package STRING_TWO_POINTER;

public class LongestPalindromicSubstring {
    public static void main(String[] args) {
        String s = "babad";
        String longestPalindrome = longestPalindrome(s);
        System.out.println("The longest palindromic substring is: " + longestPalindrome);
    }

    private static String longestPalindrome(String s) {
        int left = 0, right = s.length()-1;
        int start=0, end=0;
        for(int i=0; i<s.length(); i++){

           int l1 = expandAroundCenter(s, i, i); // odd length palindrome
           int l2= expandAroundCenter(s, i, i+1); // even length palindrome i+1 is taken
            // because we are checking for even and in
            int l=Math.max(l1, l2);
            if(l > end - start){
                start = i-(l-1)/2;
                end = i+(l)/2;
            }
        }
        return s.substring(start, end+1);
    }
    private static int expandAroundCenter(String s, int left, int right) {
        // while loop is there to check for the palindrome by expanding the left and right pointers
        while (left >= 0 && right < s.length()
                && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
       return right-left-1;// length of the palindrome
    }
}
