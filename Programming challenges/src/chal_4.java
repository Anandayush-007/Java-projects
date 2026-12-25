import java.util.Scanner;

public class chal_4 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1st no: ");
        int B = input.nextInt();
        System.out.print("Enter 2nd no: ");
        int H = input.nextInt();
        int area = (B*H)/2;
        System.out.println(area);
    }
}
