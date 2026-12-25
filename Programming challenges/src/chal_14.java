import java.util.Scanner;

public class chal_14 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = input.nextInt();
        if((num & 1) == 1){
            System.out.println(num+" is odd.");
        }else{
            System.out.println(num+" is even");
        }
    }
}
