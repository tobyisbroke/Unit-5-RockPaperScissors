import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    private static final String[] NAMES = {"rock", "paper", "scissors"};

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random generator = new Random();

        System.out.print("Enter 1 for rock, 2 for paper, or 3 for scissors >> ");
        int user = input.nextInt();

        if (user < 1 || user > 3) {
            System.out.println("Invalid choice. You must enter 1, 2, or 3.");
        } else {
            int computer = generator.nextInt(3) + 1;

            System.out.println("You chose " + NAMES[user - 1]);
            System.out.println("The computer chose " + NAMES[computer - 1]);

            int difference = (user - computer + 3) % 3;
            if (difference == 0) {
                System.out.println("It's a tie");
            } else if (difference == 1) {
                System.out.println("You win");
            } else {
                System.out.println("The computer wins");
            }
        }
        input.close();
    }
}