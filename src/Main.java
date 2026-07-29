import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // ROCK PAPER SCISSORS GAME

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"rock", "paper", "scissors"};
        String playerChoice;
        String computerChoice;
        String playAgain = "yes";

        do {
            System.out.print("Enter your move (rock, paper, scissors): ");
            playerChoice = scanner.nextLine().toLowerCase();

            if (!playerChoice.equals("rock") &&
                    !playerChoice.equals("paper") &&
                    !playerChoice.equals("scissors")) {

                System.out.println("Enter a valid move!");
                continue;
            }

            computerChoice = choices[random.nextInt(3)];
            System.out.println("Computer choice: " + computerChoice);

            if (playerChoice.equals(computerChoice)){
                System.out.println("It's a TIE 😐!");
            }
            else if(playerChoice.equals("rock") && computerChoice.equals("scissors")){
                System.out.println("You WIN 😆!");
            }
            else if(playerChoice.equals("paper") && computerChoice.equals("rock")){
                System.out.println("You WIN 😆!");
            }
            else if(playerChoice.equals("scissors") && computerChoice.equals("rock")){
                System.out.println("You WIN 😆!");
            }
            else {
                System.out.println("You LOST 😔!");
            }

            System.out.print("Play again (yes/no): ");
            playAgain = scanner.nextLine().toLowerCase();
        }while (playAgain.equals("yes"));

        System.out.println("Thanks for playing! Arigatōgozaimasu, yūzā-san.");

        scanner.close();
    }
}