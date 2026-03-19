package NUMBERS;
import java.util.*;
public class primeInRange {
    public static int Fact(int n){
        if(n==0 ||n==1){
            return n;
        }
        return n*Fact(n-1);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for(int i=2;i<=N;i++){
            boolean prime = true;
            for(int j=2;j<i;j++){
                if(i%j==0){
                    prime=false;
                    break;
                }
            }
            if(prime){
                System.out.print(i+" ");
                // System.out.print(Fact(i)+" ");
            }
        }
    }
}
