package BitManipulation;

public class SingleNumber {
    public static void main(String[] args) {
        int[] nums = {4, 1, 2, 1, 2};
        int result = singleNumber(nums);
        System.out.println("The single number is: " + result);
    }

    private static int singleNumber(int[] nums) {
        int singleNum = 0;// Initialize the variable to hold the single number
        for (int num : nums) {
            singleNum ^= num; // XOR operation
        }
        return singleNum;
    }
}
