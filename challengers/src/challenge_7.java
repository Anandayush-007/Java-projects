import java.util.Scanner;

public class challenge_7 {
    public static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the number: ");
        int number = input.nextInt();
        int palindrome = reverseOfNumber(number);
        if(palindrome==number){
            System.out.println("The entered number is palindrome.");
        }else {
            System.out.println("The entered number is not palindrome.");
        }
    }
    public static int reverseOfNumber(int number) {
        int temp = number;
        int count = 0;
        while (temp > 0) {
            count = count * 10 + temp % 10;
            temp = temp / 10;
        }
        return count;
    }
}
