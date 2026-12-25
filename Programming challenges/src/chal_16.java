import java.util.Scanner;

public class chal_16 {
    static void main() {
        System.out.print("Enter the number upto which all odd numbers to be added: ");
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int sum_1 = sum(number);
        System.out.println("Grand total upto "+number+" is "+sum_1);
    }

    public static int sum(int number) {
        int i = 1;
        int grand = 0;
        while(i<=number){
            grand=grand+i;
            i+=2;
        }return grand;
    }

}