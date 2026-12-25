import java.util.Scanner;
public class challenge_12 {
    static void main() {
        System.out.println("Welcome to occurrences array !!");
        Scanner input = new Scanner(System.in);
        int[] numArr = arrayUtility.inputArray();
        System.out.print("Enter the number to found it's occurences: ");
        int num = input.nextInt();
        int occurences = noOfOccurrences(numArr,num);
        System.out.println("Your element was found "+occurences+" times.");
    }
    public static int noOfOccurrences(int[] numarr,int num ){
        int occ=0;
        int i=0;
        while(i< numarr.length) {
            if (numarr[i] == num) {
                occ++;
            }i++;
        } return occ;
    }
}
