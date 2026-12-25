import java.util.Scanner;

public class swap {
    public static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first no:");
        int num_1 = input.nextInt();
        System.out.print("Enter the second no:");
        int num_2 = input.nextInt();

        int num_3 = num_1;
        num_1 = num_2;
        num_2 = num_3;
        System.out.println("After swapping the first number becomes " + num_1);
        System.out.println("After swapping the second number becomes "+ num_2);


    }
}
