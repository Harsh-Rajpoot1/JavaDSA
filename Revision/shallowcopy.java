import java.util.*;
public class shallowcopy {
    public static void main(String[] args){
        int[] arr = {10,50,70,40,30,60};
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        int nums[] = arr;  //Shallow copy
        nums[0] = 20;
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
