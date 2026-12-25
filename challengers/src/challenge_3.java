import java.util.Scanner;

public class challenge_3 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter thee number: ");
        int number = input.nextInt();
        boolean prime=isPrime(number);
        if (prime == true){
            System.out.println("The entered number is prime.");
        }else
            System.out.println("The entered number is not prime.");
    }

    public static boolean isPrime(int number){
        int i =2;
        while (i<number){
            if (number%i==0){
                return false;
            }i++;
        }
        return true;
    }

}


