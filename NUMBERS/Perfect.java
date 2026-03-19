package NUMBERS;

public class Perfect {
    public static void main(String[] args){
        int P=28;
        int sum=0;
        for(int i=1;i<P;i++){
            if(P%i==0){
                sum+=i;
            }
        }
        if(sum==P){
            System.out.println("perfect");
        }
    }
}
