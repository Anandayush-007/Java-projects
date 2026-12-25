import java.util.Scanner;

public class chal_9 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter any number to check whether it's odd/even: ");
        int a = input.nextInt();
        if(a%2==0){
            System.out.println("The entered number "+a+" is even.");
        }else {
            System.out.println("The entered number "+a+" is odd.");
        }
    }
}
