package edu.bishalroy.powerball;

import java.util.*;

public class PowerBallSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PowerBallGame game = new PowerBallGame();
        int totalSpent = 0, totalWon = 0;

        while (true) {
            System.out.println("Choose: 1) Pick numbers 2) Random tickets 3) Exit");
            int choice = sc.nextInt();

            if (choice == 3) break;

            Ticket winningTicket = game.generateRandomTicket();
            System.out.println("Winning numbers: " + winningTicket.getWhiteBalls() + " PowerBall: " + winningTicket.getPowerBall());

            if (choice == 1) {
                List<Integer> userNums = new ArrayList<>();
                System.out.println("Enter 5 unique white numbers (1–69): ");
                while (userNums.size() < 5) {
                    int n = sc.nextInt();
                    if (n < 1 || n > 69 || userNums.contains(n)) {
                        System.out.println("Invalid or duplicate number. Try again.");
                    } else {
                        userNums.add(n);
                    }
                }
                System.out.println("Enter PowerBall (1–26): ");
                int pb = sc.nextInt();
                Ticket userTicket = new Ticket(userNums, pb);
                int win = game.calculateWinnings(userTicket, winningTicket);
                System.out.println("Your winnings: $" + win);
                totalSpent += 2; totalWon += win;

            } else if (choice == 2) {
                System.out.println("How many tickets? ");
                int count = sc.nextInt();
                for (int i = 0; i < count; i++) {
                    Ticket t = game.generateRandomTicket();
                    int win = game.calculateWinnings(t, winningTicket);
                    totalSpent += 2; totalWon += win;
                }
                System.out.println("Random tickets played.");
            }
        }

        System.out.println("Game Over!");
        System.out.println("Total amount Spent: $" + totalSpent);
        System.out.println("Total amount Won: $" + totalWon);
        System.out.println("Net amount Loss: $" + (totalSpent - totalWon));
    }
}

