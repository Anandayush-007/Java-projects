import java.util.Scanner;

public class chal_7 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter farenheit value : ");
        float F = input.nextFloat();
        float C = (F-32)*5/9;
        System.out.println(C);

    }
}
