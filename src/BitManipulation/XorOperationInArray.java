package BitManipulation;

public class XorOperationInArray {
    public int xorOperation(int n, int start) {
        int result = 0;
        for (int i = 0; i < n; i++) {
            result ^= (start + 2 * i);// XOR operation with the current element
        }
        return result;
    }

    public static void main(String[] args) {
        XorOperationInArray xorOp = new XorOperationInArray();
        int n = 5;
        int start = 0;
        int result = xorOp.xorOperation(n, start);
        System.out.println("The result of the XOR operation in the array is: " + result);
    }
}
