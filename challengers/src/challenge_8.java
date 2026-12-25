import java.util.Scanner;

public class challenge_8 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the number: ");
        int rows = input.nextInt();
        rightPyramid(rows);

    }

    public static void rightPyramid(int maxrows){
        int row=0;
        while (row<maxrows){
            System.out.print("*");
            int i = 0;
            while(i<row){
                System.out.print(" *");
                i++;
        }
            System.out.println();
            row++;
        }
    }

}
