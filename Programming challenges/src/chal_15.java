import java.util.Scanner;
public class chal_15 {
    static void main() {
        Scanner input =  new Scanner(System.in);
        System.out.print("Enter your number: ");
        int number = input.nextInt();
        multipleTable(number);
        }
    public static void multipleTable(int number) {
        int i = 1;
        while (i <= 10) {
            System.out.println(number+" X "+i+ " = " + (number * i));
            i++;
        }
    }
}
