package Math;

public class PlusOne {
    public int[] plusOne(int[] digits) {
int n=digits.length;
for(int i=0;i<n;i++){
    if(digits[n-1-i]<9){
        digits[n-1-i]++;
        return digits;
    }
    digits[n-1-i] = 0;
}
int[] newDigits = new int[n + 1];
newDigits[0] = 1;
return newDigits;
    }
    public static void  main(String[] args) {
        PlusOne po = new PlusOne();
        int[] digits = {9,9};
        int[] result = po.plusOne(digits);
        System.out.print("Result: ");
       // why it is printing
        for (int digit : result) {
            System.out.print(digit);
        }
    }
}
