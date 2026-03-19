public class SortAccordingToAnother {
    public static void main(String[] args) {

        int[] arr1 = {2,1,2,5,7,1,9,3,6,8,8};
        int[] arr2 = {2,1,8,3};

        for(int i=0;i<arr2.length;i++){
            for(int j=0;j<arr1.length;j++){
                if(arr2[i]==arr1[j]){
                    System.out.print(arr1[j]+" ");
                }
            }
        }
    }
}