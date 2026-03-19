import java.util.*;
public class Count_frequency {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String line = sc.nextLine(); // 1,5,5,5,8,9,9,9,4,4
        String[] parts = line.split(",");
        int arr[] = new int[parts.length];
        for(int i=0;i<parts.length;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        for(int i=0;i<arr.length;i++){
            int count = 1;
            if(arr[i]==-1) continue;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                    arr[j]=-1;
                }
                
            }
            System.out.println(arr[i]+" count is "+count);
            
        }


    }
}
