import java.util.Scanner;

public class challenge_9 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the number: ");
        int rows = input.nextInt();
        ultaPyramid(rows);
    }

    public static void ultaPyramid(int maxRows){
        int row=1;
        while(row<=maxRows){
            System.out.print("*");
            int i=maxRows;
            while (i>row){
                System.out.print(" *");
                i--;
            }
            System.out.println();
            row++;

        }

    }

}
