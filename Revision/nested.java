import java.util.*;
public class nested {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the m & n: ");
        int n = sc.nextInt();
        int m = sc.nextInt();

        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }


    }
}
