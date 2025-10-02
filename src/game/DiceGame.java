package game;

import java.util.Random;
import java.util.Scanner;

public class DiceGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.println("🎲 Welcome to Dice Roller Game!");
        System.out.println("You and the computer will roll 2 dice each...");

        while (true) {
            System.out.print("\nPress ENTER to roll the dice (or type 'exit' to quit): ");
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Thanks for playing!");
                break;
            }

            // Computer roll
            int comp1 = random.nextInt(6) + 1;
            int comp2 = random.nextInt(6) + 1;
            int compTotal = comp1 + comp2;

            // Player roll
            int user1 = random.nextInt(6) + 1;
            int user2 = random.nextInt(6) + 1;
            int userTotal = user1 + user2;

            System.out.println("\nComputer rolled: " + comp1 + " + " + comp2 + " = " + compTotal);
            System.out.println("You rolled: " + user1 + " + " + user2 + " = " + userTotal);

            if (userTotal > compTotal) {
                System.out.println("🎉 You win!");
            } else if (userTotal < compTotal) {
                System.out.println("😢 Computer wins!");
            } else {
                System.out.println("😎 It's a tie!");
            }
        }

        sc.close();
    }
}
