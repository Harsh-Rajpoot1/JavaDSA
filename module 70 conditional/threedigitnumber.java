import java.util.Scanner;
public class threedigitnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n =sc.nextInt();

        if(n>9999 && n<100000){
            System.out.println("5 Digit Number ");
        }else{
            System.out.println("Not 5 Digit number");
        }
    }
}
