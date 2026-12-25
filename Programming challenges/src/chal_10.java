import java.util.Scanner;

public class chal_10 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        float a = input.nextFloat();
        System.out.print("Enter the second number: ");
        float b = input.nextFloat();
        System.out.print("Enter the third number: ");
        float c = input.nextFloat();
        if(a>b && a>c){
            System.out.println(a+" is greatest");
        } else if (b>a && b>c) {
            System.out.println(b+" is greatest");
        }else {
            System.out.println(c+" is greatest");
        }
    }
}
