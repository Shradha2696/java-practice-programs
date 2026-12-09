package Sorting;

public class SortZero {
    public static void main(String[] args) {
        int[] arr = {0, 2, 0, 1, 0, 8, 0, 1};
        int n = arr.length;
        sortZeroesAndOnes(arr, n);
        System.out.println("Sorted array");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    private static void sortZeroesAndOnes(int[] arr, int n) {
        int i=0,j=0;
        while(i<n){
          if(arr[i]==0 ){
              int temp=arr[i];
              arr[i]=arr[j];
              arr[j]=temp;
              j++;
          }
              i++;
        }
    }
    private static void sortZeroesAndOnes2(int[] arr, int n) {
        int low=0,high=n-1;
        while(low<=high){
            if(arr[low]==0 ){
                int temp=arr[low];
                arr[low]=arr[high];
                arr[high]=temp;
                high--;
            } else {
                low++;
            }
        }
    }
}


