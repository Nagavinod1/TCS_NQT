package NUMBERS;

public class GPSum {
    public static void main(String[] args) {

        int a = 2;
        int r = 3;
        int n = 4;

        int sum=0,term=a;
        for(int i =1;i<=n;i++){
            sum+=term;
            term*=r;
        }

        System.out.println("GP Sum: " + sum);
    }
}