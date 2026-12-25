import java.util.Scanner;

public class chal_11 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter year to check whether it's leap year or not: ");
        int year = input.nextInt();
        if(year % 100 ==0){
            if(year % 400==0){
                System.out.println(year+" is leap year.");
            }else{
                System.out.println(year+" is not leap year");
            }
        }else {
            System.out.println(year+" is not leap year.");
        }
    }
}