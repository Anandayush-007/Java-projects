import java.util.Scanner;
public class arrayUtility {
    public static int[] inputArray(){
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the size of elements: ");
        int size = input.nextInt();
        int[] myarr = new int[size];
        int i = 0;
        while (i< myarr.length){
            System.out.print("Please enter the element number "+(i+1)+" :");
            myarr[i] = input.nextInt();
            i++;
        }return myarr;
    }
}
