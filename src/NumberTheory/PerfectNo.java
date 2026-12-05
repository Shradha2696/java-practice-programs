package NumberTheory;

public class PerfectNo {
    public boolean checkPerfectNumber(int num) {
        if(num==1){
            return false;
        }
int sum=1;
for (int i=2;i<=Math.sqrt(num);i++){
    if (num%i==0){
        sum+=i;
        if(i*i!=num){
            sum+=num/i;
        }

    }
}
return sum == num;
}

    public static void main(String[] args) {
        PerfectNo pn = new PerfectNo();
        int num = 1;
        boolean result = pn.checkPerfectNumber(num);
        System.out.println("Is " + num + " a perfect number? " + result);
    }
}
