import java.util.Scanner;

public class challenge_2 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num_1 = input.nextInt();
        System.out.print("Enter the second number: ");
        int num_2 = input.nextInt();
        int gcd = greatestCommonFactor(num_1,num_2);
        System.out.println("The greatest common factor of "+num_1+" & "+num_2+" is "+gcd);

    }
    public static int greatestCommonFactor(int num_1,int num_2){
        int i=2;
        int gcd=1;
        int least= least(num_1,num_2);
        while (i<=least){
            if (num_1%i==0 && num_2%i==0){
                gcd=i;
            }i++;

        }return gcd;

    }
    public static int least(int num_1,int num_2){
        if (num_1<num_2){
            return num_1;
        }else
            return num_2;
    }

}
