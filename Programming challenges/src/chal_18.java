import java.util.Scanner;

public class chal_18 {
    static void main() {
        System.out.print("Enter the number: ");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        int sum = sumOfDigits(num);
        System.out.println("The sum of digits of "+num+" is "+sum);

    }

    public static int sumOfDigits(int num){
        int count=0;
        int i=0;
        int temp=num;
        while(i<temp){
            count=count+temp%10;
            temp=temp/10;
            i++;
        }return count;
    }

}
