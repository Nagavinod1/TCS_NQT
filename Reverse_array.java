import java.util.*;
public class Reverse_array {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in); // 10 52 04 5 2 56 54
        String input = sc.nextLine();
        String parts[] = input.split(" ");
        int arr[] = new int[parts.length];
        for(int i = 0 ;i<parts.length;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        for( int i=parts.length-1;i>=0;i--){
            System.out.print(arr[i]+" ") ;
        }

    }
}
