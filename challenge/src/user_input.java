import java.util.Scanner;

public class user_input {
    public static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name:");
        String name = input.nextLine();
        System.out.println("Hello !! " + name);
        System.out.print("Also enter your age:");
        int age = input.nextInt();
        System.out.println("OK so you're " + age +" years old");

    }
}
