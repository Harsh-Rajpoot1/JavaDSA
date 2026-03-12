import java.util.Arrays;

public class sorting{
    public static void main(String[] args){
        int[] arr = {10,50,40,30,20};
        int n = arr.length;

        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        Arrays.sort(arr);
        System.out.println();
          for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

    }
}


