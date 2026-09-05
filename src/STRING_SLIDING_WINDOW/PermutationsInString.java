package STRING_SLIDING_WINDOW;

import java.util.HashMap;
import java.util.stream.Collectors;

public class PermutationsInString {
    /*Input: s1 = "ab", s2 = "eidbaooo"
Output: true
Explanation: s2 contains one permutation of s1 ("ba").*/
    public boolean checkInclusion(String s1, String s2) {
        int left=0;
        HashMap<Character, Long> s2Map=new HashMap<>();
       HashMap<Character, Long> s1Map =
               s1.chars().mapToObj(c -> (char) c)
                       .collect(Collectors.groupingBy(c -> c, HashMap::new, Collectors.counting()));
        for(int right=0;right<s2.length();right++){
            s2Map.put(s2.charAt(right), s2Map.getOrDefault(s2.charAt(right), 0L) + 1);
            while(right-left+1>s1.length()){
                s2Map.put(s2.charAt(left), s2Map.get(s2.charAt(left)) - 1);
                if (s2Map.get(s2.charAt(left)) == 0) {
                    s2Map.remove(s2.charAt(left));
                }
                left++;
            }
            if(s2Map.equals(s1Map)){
                return true;
            }
        }
 return false;
    }
    public static void main(String[] args) {
        PermutationsInString sol = new PermutationsInString();
        String s1 = "ab";
        String s2 = "eidbaooo";
        boolean result = sol.checkInclusion(s1, s2);
        System.out.println("Does s2 contain a permutation of s1? " + result);
    }
}
