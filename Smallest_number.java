import java.util.*;
public class Smallest_number {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String line = sc.nextLine();
        String[] parts = line.split(" ");
        int arr[] =new int[parts.length];
        for(int i=0;i<parts.length;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        int min=arr[0];
        for(int i=1;i<arr.length;i++){
            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.print("SMALLEST IS : "+min);
    }
}