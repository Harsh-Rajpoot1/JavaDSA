package Arraylist;

import java.util.Arrays;

public class sorting{
    public static void main(String[] args){
        int[] arr = {10,20,30,40,50};
        int n = arr.length;

        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        }
        Arrays.sort(arr);
        System.out.println();
        
          for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        }

    }
}
