import java.util.Scanner;

public class chal_12 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        float a = input.nextFloat();
        System.out.print("Enter the second number: ");
        float b = input.nextFloat();
        System.out.print("Enter the third number: ");
        float c = input.nextFloat();
        float grade = (a+b+c)/3;

        if(grade>90){
            System.out.println("You got A grade");
        } else if (grade<=90 && grade>75) {
            System.out.println("You got B grade");
        } else if (grade<=75 && grade>60) {
            System.out.println("You got C grade");
        } else if (grade>30 && grade <= 60) {
            System.out.println("You got D grade");
        }else{
            System.out.println("You got F grade");
        }
    }
}
