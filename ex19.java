import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int secret = 7;
        int guess;

        do {
            System.out.print("Guess the number: ");
            guess = input.nextInt();

            if (guess > secret) {
                System.out.println("Too high");
            } else if (guess < secret) {
                System.out.println("Too low");
            } else {
                System.out.println("Correct!");
            }

        } while (guess != secret);
    }
}
