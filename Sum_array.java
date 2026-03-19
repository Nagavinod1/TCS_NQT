import java.util.*;
public class Sum_array {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String line = sc.nextLine();
        String[] parts = line.split(" ");
        int[] arr=new int[parts.length];
        for(int i=0;i<parts.length;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        int arrsum=0;
        for(int i=0;i<arr.length;i++){
            arrsum+=arr[i];
        }
        System.out.println(arrsum);

    }
}
