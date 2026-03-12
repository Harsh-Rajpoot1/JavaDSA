import java.util.Scanner;

public class marks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks:");
        int n = sc.nextInt();

        if(n>=81 && n<=100){
            System.out.println("Marks are very good");
        }
        else if(n>=61 && n<=80){
            System.out.println("Marks are good");
        }
        else if(n>=41 && n<=60){
            System.out.println("Marks are Average");
        }
        else{
            System.out.println("Fail");
        }
    }
}
