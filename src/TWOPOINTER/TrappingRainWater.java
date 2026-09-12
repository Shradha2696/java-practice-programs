package TWOPOINTER;

public class TrappingRainWater {
    public int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = height[left], rightMax = height[right];// initialize the two pointers and their max heights
        int totalWater = 0;
        while (left < right) {// while the two pointers do not meet
            if(leftMax<rightMax){// move the pointer with the smaller max height
                left++;
                leftMax=Math.max(leftMax,height[left]);
                totalWater+=leftMax-height[left];// add the water trapped at the current position - the difference between the max height and the current height
            } else {
                right--;
                rightMax=Math.max(rightMax,height[right]);
                totalWater+=rightMax-height[right];// add the water trapped at the current position - the difference between the max height and the current height
            }
        }
        return totalWater;
    }
    public static void main(String[] args) {
        TrappingRainWater obj = new TrappingRainWater();
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        int result = obj.trap(height);
        System.out.println("Total trapped rain water: " + result);
    }
}
