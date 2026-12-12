package Sorting;

public class SortArrayByParityII {
    public int[] sortArrayByParityII(int[] A) {
        int n = A.length;
        int[] result = new int[n];
        int evenIndex = 0, oddIndex = 1;

        for (int i = 0; i < n; i++) {
            if (A[i] % 2 == 0) {
                result[evenIndex] = A[i];
                evenIndex += 2;
            } else {
                result[oddIndex] = A[i];
                oddIndex += 2;
            }
        }

        return result;
    }
    public static void main(String[] args) {
        SortArrayByParityII solution = new SortArrayByParityII();
        int[] A = {4, 2, 5, 7};
        int[] result = solution.sortArrayByParityII(A);
        System.out.println("Result array:");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
