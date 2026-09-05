package STRING_SLIDING_WINDOW;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class MinimumWindowSubstring {
    public String minWindow(String s, String t) {

        HashMap<Character, Integer> map = new HashMap<>();
        for(char c : t.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        int left=0,count=t.length();
        int minLength=Integer.MAX_VALUE;
        String result="";
        for(int right=0; right<s.length(); right++) {
            char rChar = s.charAt(right);
            if(map.containsKey(rChar)){
                if(map.get(rChar) > 0) count--;// if the character at right is part of t, we need to decrease count
                map.put(rChar, map.get(rChar) - 1);// decrease the count of the character in the map
            }
            while(count==0){
                if(right-left+1<minLength){//if the current window is smaller than the previous minimum window, update the result
                    minLength=right-left+1;
                    result=s.substring(left,right+1);
                }
                char lChar = s.charAt(left);
                if(map.containsKey(lChar)){//undo the changes made to the map and count when moving the left pointer
                    map.put(lChar, map.get(lChar) + 1);
                    if(map.get(lChar) > 0) count++;//
                }
                left++;
            }
        }
        return result;
        }
    public static void main(String[] args) {
        MinimumWindowSubstring obj = new MinimumWindowSubstring();
        String s = "ADOBECODEBANC";
        String t = "ABC";
        String result = obj.minWindow(s, t);
        System.out.println("The minimum window substring is: " + result);
    }
}
