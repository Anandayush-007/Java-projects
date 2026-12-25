import java.util.Scanner;
public class challenge_4 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the number: ");
        int num = input.nextInt();
        int rev = reverseOfNumber(num);
        System.out.println("The reverse of num "+num+" is equal to "+rev);
    }
    public static int reverseOfNumber(int num){
        int temp=num;
        int count=0;
        while(temp>0){
            count=count*10+temp%10;
            temp=temp/10;
        }return count;
    }
}
