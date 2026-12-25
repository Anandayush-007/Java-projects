import java.util.Scanner;

public class prob2 {
    public static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name:");
        String name = input.nextLine();
        System.out.println("Welcome "+name+" to KG coding.");
        System.out.println();
        System.out.print("Enter the first number:");
        int num_1 = input.nextInt();
        System.out.print("Enter the second number:");
        int num_2 = input.nextInt();
        int num_3= num_1 + num_2;
        System.out.println("The sum of two numbers is: " + num_3);

    }
}
