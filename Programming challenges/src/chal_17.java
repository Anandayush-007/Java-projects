import java.util.Scanner;

public class chal_17 {
    static void main() {
        System.out.print("Enter the number for finding it's factorial: ");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        int factorial = factorialOfNum(num);
        System.out.println("Factorial of "+num+" is "+factorial);
    }

    public static int factorialOfNum(int num) {
        int i = 2;
        int fact =1;
        if(i<2){
            return 1;
        }
        while (i <= num) {
            fact = fact*i;
            i++;

        }return fact;
    }
}
