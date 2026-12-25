import java.util.Scanner;
public class challenge_11 {
    static void main() {
        int[] arr = arrayUtility.inputArray();
        long sum = sumOf(arr);
        System.out.println("The sum of numbers are: "+sum);
        int average = average(arr);
        System.out.print("The average of numbers are: "+average);}
    public static long sumOf(int[] arr){
        long sum = 0;
        int i =0;
        while (i< arr.length){
            sum+=arr[i];
            i++;}
        return sum;}
    public static int average(int[] arr){
        long average = sumOf(arr);
        return (int) (average/ arr.length);
    }
}
