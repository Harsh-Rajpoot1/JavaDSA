import java.util.*;
public class sorting {
    public static void main(String[] args){
        int[] arr = {10,40,50,32,64,30,42,5};
        int n = arr.length;

        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }   // for sorting of array
        Arrays.sort(arr);
        System.out.println();
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
