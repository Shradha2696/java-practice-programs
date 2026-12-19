package TWOPOINTER;

import java.util.HashMap;

public class DiffBetweenStrings {
    public char findTheDifference(String s, String t) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(char c : s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for(char c : t.toCharArray()){
            if(!map.containsKey(c) || map.get(c) == 0){
                return c;
            }
            map.put(c, map.get(c) - 1);
        }
        return '\0';
//complexity is O(n) and space complexity is O(n)
    }

    public static void main(String[] args) {
        DiffBetweenStrings obj = new DiffBetweenStrings();
        String s = "abcd";
        String t = "abcde";
        char difference = obj.findTheDifference(s, t);
        System.out.println("The extra character in string t is: " + difference);
    }
}
