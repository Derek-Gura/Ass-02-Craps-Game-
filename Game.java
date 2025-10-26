import java.util.Random;
import java.util.Scanner;

public class Game {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Welcome to Craps!\n");

        boolean playAgain = true;

        while (playAgain) {
            System.out.println("Press Enter to roll the dice...");
            scanner.nextLine();

            int die1 = rand.nextInt(6) + 1;
            int die2 = rand.nextInt(6) + 1;
            int sum = die1 + die2;

            System.out.println("Rolled: " + die1 + " + " + die2 + " = " + sum);

            // First roll
            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("Craps! You lost.");
            } else if (sum == 7 || sum == 11) {
                System.out.println("Natural! You won!");
            } else {
                int point = sum;
                System.out.println("Point is set to " + point + ". Keep rolling until you make the point or roll a 7.");

                boolean rolling = true;
                while (rolling) {
                    System.out.println("Press Enter to roll the dice...");
                    scanner.nextLine();

                    die1 = rand.nextInt(6) + 1;
                    die2 = rand.nextInt(6) + 1;
                    sum = die1 + die2;

                    System.out.println("Rolled: " + die1 + " + " + die2 + " = " + sum);

                    if (sum == point) {
                        System.out.println("Made the point! You won!");
                        rolling = false;
                    } else if (sum == 7) {
                        System.out.println("Rolled a 7. You lost!");
                        rolling = false;
                    } else {
                        System.out.println("Trying for point...");
                    }
                }
            }

            // Ask to play again
            System.out.print("Do you want to play again? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            if (!response.equals("yes")) {
                playAgain = false;
                System.out.println("Thanks for playing Craps!");
            }
        }

        scanner.close();
    }
}