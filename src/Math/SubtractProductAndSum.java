package Math;

public class SubtractProductAndSum {
    public int subtractProductAndSum(int n) {
        int product = 1;
        int sum=0;
        while(n>0){
            int digit = n % 10;
            product *= digit;
            sum += digit;
            n /= 10;
        }
        return product - sum;
    }
    public static void main(String[] args) {
        SubtractProductAndSum sp = new SubtractProductAndSum();
        int n = 234;
        int result = sp.subtractProductAndSum(n);
        System.out.println("The result of subtracting the sum from the product of digits of " + n + " is: " + result);
    }
}
