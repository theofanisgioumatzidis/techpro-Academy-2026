package rollingaddmaven;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Scanner scanner = new Scanner(System.in);

        double firstNumber = 0;
        double secondNumber = 0;
        double thirdNumber = 0;

        boolean initialized = false;
        int counter = 0;
        while (true) {
            if (initialized) {
                System.out.println(firstNumber+secondNumber+thirdNumber);
                
            }
            System.out.println("Enter a number (or 'x' to exit):");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("x")) {
                break;
            }
            double value = Double.parseDouble(input);
            firstNumber = secondNumber;
            secondNumber = thirdNumber;
            thirdNumber = value;
            if (!initialized) {
                counter++;

                if (counter == 3){
                    initialized = true;
                }
            }
        }
        scanner.close();
    }
}