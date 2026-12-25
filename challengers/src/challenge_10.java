import java.util.Scanner;

public class challenge_10 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the number: ");
        int rows = input.nextInt();
        leftPyramid(rows);
    }

    public static void leftPyramid(int maxRows){
        int row=1;
        while (row<=maxRows){
            int i=maxRows;
            while (i>row){
                System.out.print(" ");
                i--;
            }
            System.out.print("*");
            row++;
            System.out.println();
        }

    }
}
