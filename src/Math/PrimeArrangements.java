package Math;

public class PrimeArrangements {
    public int numPrimeArrangements(int n) {
        int count = 0;
        for(int i=1;i<=n;i++){
            if(isPrime(i)){
count++;
            }
        }
    return factorial(count) * factorial(n - count);
    }

    private boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
    private int factorial(int num) {
        int result = 1;
        for (int i = 2; i <= num; i++) {
            result = (result * i);
        }
        return result;
    }

    public static void main(String[] args) {
        PrimeArrangements pa = new PrimeArrangements();
        int n = 5;
        int result = pa.numPrimeArrangements(n);
        System.out.println("The number of valid arrangements of the first " + n + " positive integers is: " + result);
    }
}
