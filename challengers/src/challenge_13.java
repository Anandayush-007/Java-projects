public class challenge_13 {
    static void main() {
        System.out.println("Welcome to Array maximum & minimum findings !!!");
        int[] numArr = arrayUtility.inputArray();
        int max =maximum(numArr);
        int min =minimum(numArr);
        System.out.println("The maximum element in entered array is "+max);
        System.out.println("The minimum element in entered array is "+min);
    }
    public static int maximum(int[] numarr){
        if(numarr==null || numarr.length==0) return -1;
        int max = numarr[0];
        int i = 1;
        while(i<numarr.length) {
            if (numarr[i] > max) {
                max = numarr[i];
            }i++;
        }
        return max;
    }
    public static int minimum(int[] numarr){
        if(numarr==null || numarr.length==0) return -1;
        int min = numarr[0];
        int i = 1;
        while(i<numarr.length){
            if(numarr[i]<min){
                min = numarr[i];
            }i++;
        }
        return min;
    }
}
