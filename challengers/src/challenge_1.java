import java.util.Scanner;
public class challenge_1 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the 1st number: ");
        int num_1 = input.nextInt();
        System.out.print("Enter the 2nd number: ");
        int num_2 = input.nextInt();
        int lcmOfNum = leastCommonFactor(num_1, num_2);
        System.out.println("The LCM of 2 numbers " + num_1 + " " + num_2 + " are " + lcmOfNum);
    }

    public static int leastCommonFactor(int num_1, int num_2) {
        int i=1;
        while (true){
            int factor = num_1*i;
            if (factor%num_2 ==0){
                return factor;
            }i++;
        }
    }
}


