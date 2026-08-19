package demo;

import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {

public static void main(String[] args) {
        
        //Matrix initialization.
        int[][] mat = {{1, 2, 3, 4},
                       {5, 6, 7, 8},
                       {9, 10, 11, 12},
                       {13, 14, 15, 16}};
        int n = mat.length; // no. of rows
        int m = mat[0].length; // no. of columns n*m
        for (int i=0;i<n; i++) {
        	for (int j=0;j<m ;j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
        List<Integer> ans = printSpiral(mat);
        System.out.println(ans);
    }

private static List<Integer> printSpiral(int[][] mat) {
	int n = mat.length; // no. of rows
    int m = mat[0].length; // no. of columns n*m
    List<Integer> ans = new ArrayList<>();
    // Initialize the pointers required for traversal.
    int top = 0, left = 0, bottom = n - 1, right = m - 1;
    //left->right top->bottom right->left bottom->top
    while (top <= bottom && left <= right) {
        // For moving left to right
        for (int i = left; i <= right; i++){
            ans.add(mat[top][i]);}

        top++;
    
    for (int i=top;i<=bottom;i++){
    	ans.add(mat[i][right]);
    }
    right--;
 // For moving right to left.
    if (top <= bottom) {
        for (int i = right; i >= left; i--)
            ans.add(mat[bottom][i]);

        bottom--;
    }

    // For moving bottom to top.
    if (left <= right) {
        for (int i = bottom; i >= top; i--)
            ans.add(mat[i][left]);

        left++;
    }
}
	return ans;
}


}
