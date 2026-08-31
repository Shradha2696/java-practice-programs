package PREFIXSUM;

public class ProductOfArrayExceptItself {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
res[0]=1;
for(int i=1;i<n;i++){
    res[i]=res[i-1]*nums[i-1];
    }
int rightprod=1;
for (int r=n-1;r>=0;r--){
    res[r]=res[r]*rightprod;
    rightprod*=nums[r];
}
return res;
}
    public static void main(String[] args) {
        ProductOfArrayExceptItself sol = new ProductOfArrayExceptItself();
        int[] arr = {2, 3, 4, 5};
        int[] result = sol.productExceptSelf(arr);
        System.out.print("The product of array except itself is: [");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
            if (i < result.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
