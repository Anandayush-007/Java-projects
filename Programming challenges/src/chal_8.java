import java.util.Scanner;

public class chal_8 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the no: ");
        int a = input.nextInt();
        if(a<0){
            System.out.println("The entered number is negative.");
        } else if (a == 0) {
            System.out.println("The entered number is zero.");
        }else{
            System.out.println("The entered number is positive.");
        }
    }
}
