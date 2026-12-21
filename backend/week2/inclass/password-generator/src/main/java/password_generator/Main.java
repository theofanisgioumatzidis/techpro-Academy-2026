package password_generator;

import java.util.Scanner;

import org.apache.commons.lang3.RandomStringUtils;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int passLength = 0;
        int selection = 0;
        int numberOfPasses = 0;

        System.out.println("====== PASSWORD GENERATOR ======");
        System.out.println();
        while(true){
            
            while(true) {
                System.out.print("Password length:");
                passLength = scanner.nextInt();
                if(passLength < 8 || passLength > 64) {
                    System.out.println("Password length has to be between 8 and 64 characters. Please try again.");
                    System.out.println();
                    continue;
                }
                System.out.println();
                System.out.println("Select password type:\r\n" + //
                                "1. Numbers only\r\n" + //
                                "2. Letters only\r\n" + //
                                "3. Alphanumeric\r\n" + //
                                "4. Printable characters\r\n" + //
                                "");

                System.out.println();
                System.out.print("Selection: ");
                selection = scanner.nextInt();

                System.out.print("Number of passwords: ");
                numberOfPasses = scanner.nextInt();
                if (numberOfPasses < 1 || numberOfPasses > 20) {
                    System.out.println("Number of passwords has to be between 1 and 20");
                    continue;
                } else {
                    break;
                }
            }

            System.out.println("Generated passwords:");
            for (int i = 0; i<numberOfPasses; i++ ){
                switch(selection){
                    case 1:
                        String strength = (passLength >= 15) ? "Weak" : "Medium";
                        System.out.println((i+1) + ". " + RandomStringUtils.secure().nextNumeric(passLength) + strength);    
                        break;
                    case 2:
                        strength = (passLength >= 11) ? "Weak" : (passLength >= 15) ? "Medium" : "Strong";
                        System.out.println((i+1) + ". " + RandomStringUtils.secure().nextAlphabetic(passLength) + strength);
                        break;
                    case 3:
                        strength = (passLength >= 11) ? "Medium" : "Strong";
                        System.out.println((i+1) + ". " + RandomStringUtils.secure().nextAlphanumeric(passLength) + strength);
                        break;
                    case 4:
                        strength = (passLength >= 11) ? "Medium" : "Strong";
                        System.out.println((i+1) + ". " + RandomStringUtils.secure().nextPrint(passLength) + strength);
                        break;
                }
            }
            System.out.print("Do you want to get more passwords? [1-> yes, 2-> no]: ");
            if (scanner.nextInt() == 2) {
                break;
            }
        }
        scanner.close();
    }
}