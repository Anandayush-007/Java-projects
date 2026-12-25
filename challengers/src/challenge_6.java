import java.util.Scanner;

public class challenge_6 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the number: ");
        int number = input.nextInt();
        int armstrong = armstrongNum(number);
        if (armstrong==number){
            System.out.println("Entered number is an armstrong number.");
        }else
            System.out.println("Entered number is not an armstrong number.");
    }
    public static int countDigits(int number){
        int count=0;
        int temp =number;
        while (temp>0){
            temp=temp/10;
            count++;
        }return count;
    }

    public static int powerOfDigits(int num_1,int num_2){
        int i=0;
        int result=1;
        while (i<num_2){
            result*=num_1;
            i++;
        }return result;
    }

    public static int armstrongNum(int number){
        int noOfDigits=countDigits(number);
        int finalNum = 0;

        while (number>0){
            int lastdigit = number%10;
            finalNum+= powerOfDigits(lastdigit,noOfDigits);
            number/=10;
        }return finalNum;

        }
    }
