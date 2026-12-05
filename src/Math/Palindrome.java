package Math;

public class Palindrome {
    public boolean isPalindrome(int x) {
        int ans = 0, temp = x, ld = 0;
        if (x < 0) return false;

        while (x != 0) {
            ld = x % 10;

            ans = ans * 10 + ld;
            x = x / 10;
        }

        return temp == ans;
    }
}
