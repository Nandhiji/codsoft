
import java.util.Scanner;

class Task1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int score = 0;
        char playagain = 'y';
        while (playagain == 'y' || playagain == 'Y') {
            int random = (int) (Math.random() * 100) + 1;
            int attempt = 5;
            boolean guessed = false;
            System.out.println("guess the number between 1 and 100");
            System.out.println("you have " + attempt + " attempts");

            while (attempt > 0) {
                System.out.println("enter your guess:");
                int num = sc.nextInt();
                if (num == random) {
                    System.out.println("correct answer");
                    guessed = true;
                    score++;
                    break;
                } else if (num < random) {
                    System.out.println("too low");
                } else {
                    System.out.println("too high");
                }
                attempt--;
                System.out.println("attempts left: " + attempt);
            }
            if (!guessed) {
                System.out.println("game over");
                System.out.println("you lost! the correct number was: " + random);
                System.out.println("your score: " + score);

                System.out.println("do you want to play again? (y/n)");
                playagain = sc.next().charAt(0);
            }
            System.out.println("thank you for playing! your final score is: " + score);
        }
    }
}
