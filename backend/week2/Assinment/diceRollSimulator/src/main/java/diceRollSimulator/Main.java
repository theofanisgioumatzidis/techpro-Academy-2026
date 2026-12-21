package diceRollSimulator;

import java.util.Scanner;
import org.apache.commons.lang3.RandomUtils;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Wellcome to the Dice Roll Simulator");
        System.out.println("\n-*-*-*-*-*-*-*-*-*-*-*-*-*-*\n");
        
        // Take and validate the number of rolls 
        int wrongInputCount = 0;
        int diceRolls = 0;
        while (true){
            System.out.print("How many times do you want the dices to be rolled? : ");
            diceRolls = scanner.nextInt();
            if (diceRolls <= 0) {
                if (wrongInputCount == 10) {
                    System.out.println("You are not taking this seriously. Take a break and come back later. >(");
                    scanner.close();
                    return;
                }
                System.out.println("That's not a valid number. Give it another try!");
                wrongInputCount++;
            } else {
                break;
            }
        }

        // Roll the dices and keep sounters for statistics
        int sameValueCount = 0;
        int sum7Count = 0;
        int totalSum = 0;
        int maxSum = 0;
        int minSum = 6;
        for (int rollsCount = 0; rollsCount < diceRolls ; rollsCount++) {
            int dice1 = RandomUtils.insecure().randomInt(1, 7);
            int dice2 = RandomUtils.insecure().randomInt(1, 7);
            int sum = dice1 + dice2;
            sameValueCount += (dice1 == dice2) ? 1 : 0;
            sum7Count += ((dice1 + dice2) == 7 ) ? 1 : 0;
            totalSum += sum;
            if (maxSum < sum) {
                maxSum = sum;
            }

            if (minSum > sum) {
                minSum = sum;
            }
            System.out.println("Dice1: " + dice1 + " - Dice2: " + dice2);
        }

        // Print the Statistics
        System.out.println("\n-*-*-*-*-*-*-*-*-*-*-*-*-*-*\n");
        System.out.println("All dice were rolled and here some statistics about the rolls: \n");
        System.out.println("The dices we doubles or had the same value " + sameValueCount + " times.");
        System.out.println("The sum of a dice roll summed to 7: " + sum7Count + " times.");
        System.out.println("The average sum was: " + (totalSum/diceRolls) + ".");
        System.out.println("The max sum was " + maxSum + " while the min was " + minSum + ".");
        System.out.println("The dices came out doubles " + (100.0 * sameValueCount/ diceRolls) + "% of the time");

        System.out.println();

        scanner.close();
    }
}