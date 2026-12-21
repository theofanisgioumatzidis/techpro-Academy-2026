import java.util.Scanner;

public class FactorialEval {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("n=? : ");
        int n = scanner.nextInt(); 

        System.out.println();
        System.out.println(factorial(n));
    }

    private static int factorial(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n*factorial(n-1);
        }
    }
    
}
