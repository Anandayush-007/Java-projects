import java.util.Scanner;

public class chal_6 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1st no: ");
        float p = input.nextFloat();
        System.out.print("Enter 2nd no: ");
        float r = input.nextFloat();
        System.out.print("Enter 3rd no: ");
        float t = input.nextFloat();
        float ci = (float) (p* Math.pow ((1+r/100),t));
        System.out.println(ci);
    }
}
