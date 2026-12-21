package bankapp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double balance = 1000;
        double withdrawSession = 0;
        while (true){
            System.out.println("1. Check balance\r\n" + //
                        "2. Deposit money\r\n" + //
                        "3. Withdraw money\r\n" + //
                        "4. Exit\r\n" );
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    break;
                case 2:
                    System.out.print("Type the ammount you want to deposit: ");
                    double deposit = scanner.nextDouble();
                    if (checkInput(deposit)) {
                        balance += deposit;
                    }
                    
                    break;
                case 3:
                    System.out.print("Type the ammount you want to withdraw: ");
                    double withdraw = scanner.nextDouble();
                    if (checkInput(withdraw)) {
                        if (balance > withdraw && (withdrawSession + withdraw) < 500.0) {
                            balance -= withdraw;
                            withdrawSession += withdraw;
                        } else {
                            System.out.println("You cant deposit that much");
                        }
                    }
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Incorect option");
                    break;
            }
            System.out.println("Your balance is: " + balance + "€");
            
        }

        
    }

    public static boolean checkInput(double input){
        if (input <= 0) {
            System.out.println("Amount cant be zero or negative" );
            return false;
        }


        return true;

    }
}