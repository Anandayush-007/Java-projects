import java.util.Scanner;

public class chal_13 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        if(age<13){
            System.out.println("Munna ho tum.");
        } else if (age<20 && age>=13) {
            System.out.println("Abhi Teenager ho tum.");
        } else if (age<60 && age>=20) {
            System.out.println("Ab adult ho gye ho!!");
        }else{
            System.out.println("Dadaji aap!!");
        }
    }
}
