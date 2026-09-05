package SLIDINGWINDOW;

import java.util.HashMap;
import java.util.Map;

public class FruitsIntoBaskets {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> frequency = new HashMap<>();
        int length = 0;
        for(int right=0,left=0;right<fruits.length;right++){
            frequency.put(fruits[right], frequency.getOrDefault(fruits[right], 0) + 1);
            if(frequency.size() > 2){
                while(frequency.size() > 2){
                    frequency.put(fruits[left], frequency.get(fruits[left]) - 1);
                    if(frequency.get(fruits[left]) == 0){
                        frequency.remove(fruits[left]);
                    }
                    left++;
                }
            }
            length = Math.max(length, right - left + 1);
        }
        return length;
    }
    public static void main(String[] args) {
        FruitsIntoBaskets obj = new FruitsIntoBaskets();
        int[] fruits = {0,1,2,2};
        int result = obj.totalFruit(fruits);
        System.out.println("Maximum number of fruits: " + result);
    }
}
