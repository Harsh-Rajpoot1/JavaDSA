import java.util.*;
public class pattern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the n:");
        int n = sc.nextInt();

        for(int i=1;i<=n-1;i++){
            for(int j=1;j<=n-1;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
