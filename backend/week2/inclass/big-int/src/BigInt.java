import java.util.Arrays;

public class BigInt {

    public static void main(String[] args) {
        int[] digits = {9,9};
        System.out.println("----------------------");
        System.out.println(Arrays.toString(digits));
        digits = plusOne(digits);
        System.out.println(Arrays.toString(digits));
    }


    public static int[] plusOne(int[] digits) {

        for (int i=digits.length-1; i>=0; i--) {
            if (digits[i] == 9) {
                digits[i] = 0;
            } else {
                digits[i] += 1;
                break;
            }         

            if (i == 0 ) {
                digits = new int[digits.length + 1];
                Arrays.fill(digits, 0);
                digits[0] = 1;
            } 
                
        }
        return digits;    
        
    }
    
}
