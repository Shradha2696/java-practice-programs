package TWOPOINTER;

public class TWOSUM {
    public int[] twoSum(int[] numbers, int target) {
        int right = numbers.length - 1;
        int left = 0;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1}; // Return 1-based indices
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{-1, -1}; // Return -1 if no solution is found
    }
    public static void main(String[] args) {
        TWOSUM obj = new TWOSUM();
        int[] numbers = {2, 7, 11, 15};
        int target = 14;
        int[] result = obj.twoSum(numbers, target);
        System.out.println("Indices of the two numbers that add up to the target: [" + result[0] + ", " + result[1] + "]");
    }
}
