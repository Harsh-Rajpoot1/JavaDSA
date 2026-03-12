import java.util.*;
public class Arrayloop2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int[] arr = new int[7];

        for(int i=0;i<=6;i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0;i<=6;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
