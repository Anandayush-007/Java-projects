import java.util.Scanner;

public class challenge_5 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the num upto which u want fibbonaci series: ");
        int num = input.nextInt();
        System.out.println("The fibonacci series are: ");
        fibonacciSeries(num);
    }
    public static void fibonacciSeries(int num_1){
        int first=0 , second = 1;
        if (num_1<=0) return;
        System.out.print("0 ");
        if (num_1==1) return;
        System.out.print("1 ");
        while (num_1>first+second){
            int third = first+second;
            System.out.print(third+" ");
            first=second;
            second=third;
        }
    }
}
