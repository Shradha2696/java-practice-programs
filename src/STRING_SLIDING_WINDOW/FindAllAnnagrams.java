package STRING_SLIDING_WINDOW;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class FindAllAnnagrams {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<>();
        if(s.length() < p.length()) return list;
        HashMap<Character, Integer> map = new HashMap<>();
        for(char c : p.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        int left=0,count=p.length();
        for(int right=0; right<s.length(); right++) {
            char rChar = s.charAt(right);
            int val=map.getOrDefault(rChar, 0);
            if(val>0) count--;// if the character at right is part of p, we need to decrease count
            map.put(rChar, val-1);

            if(count==0) list.add(left);// if count is 0, we found an anagram, add left pointer to the list

            if(right-left+1==p.length()){//reached the size of p, need to move left pointer
                char lChar = s.charAt(left);
                int lVal=map.getOrDefault(lChar, 0);
                if(lVal>=0) count++; // if the character at left was part of p, we need to increase count
                map.put(lChar, lVal+1);
                left++;
            }

        }
return list;
    }
    public static void main(String[] args) {
        FindAllAnnagrams obj = new FindAllAnnagrams();
        String s = "cbaebabacd";
        String p = "abc";
        List<Integer> result = obj.findAnagrams(s, p);
        System.out.println("The starting indices of p's anagrams in s are: " + result);
    }
}
