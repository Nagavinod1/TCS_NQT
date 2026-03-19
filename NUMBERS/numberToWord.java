package NUMBERS;

public class numberToWord {
    public static void main(String[] args){
        String[] words={"zero","one","two","three","four","five","six","seven","eight","nine"};
        int n = 1254;
        //access to reverse and print by last digit become first to last access
        int rev=0;
    
        while(n>0){
            int last=n%10;
            rev=rev*10+last;
            n=n/10;
        }
        while(rev>0){
            int last=rev%10;
            System.out.print(words[last]+" ");
            rev/=10;
        }
    }
}
