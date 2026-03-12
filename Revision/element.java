import java.util.*;
public class element{
    public static void main(String[] args){
        int[] arr ={ 10,3,56,9,52,47,86};
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        Arrays.sort(arr);
        System.out.println();
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    }

}