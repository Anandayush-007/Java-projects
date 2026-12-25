import java.sql.SQLOutput;
import java.util.Scanner;

public class chal_5 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1st no: ");
        int P = input.nextInt();
        System.out.print("Enter 2nd no: ");
        int R = input.nextInt();
        System.out.print("Enter 3rd no: ");
        int T = input.nextInt();
        int SI = (P*R*T)/100;
        System.out.println(SI);

    }
}
