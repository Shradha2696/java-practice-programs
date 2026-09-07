package TWOPOINTER;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int maxArea = maxArea(height);
        System.out.println("Maximum area of water that can be contained: " + maxArea);
    }

    private static int maxArea(int[] height) {
        int l=0,r=height.length-1,maxArea=0;
        while(l<r){
            int area=Math.min(height[l],height[r])*(r-l);
            maxArea=Math.max(maxArea,area);
            if(height[l]<height[r]) l++;
            else r--;
        }
        return maxArea;
    }
}
