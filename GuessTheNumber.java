import java.util.Scanner;

public class GuessTheNumber {
    public static void main(String[] args) {
        int secret = (int)(Math.random() * 100) + 1;
        int attempts = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("🎯 Guess a number between 1 and 100!");

        while (true) {
            System.out.print("Your guess: ");
            int guess = sc.nextInt();
            attempts++;

            if      (guess < secret) System.out.println("⬆ Too Low!");
            else if (guess > secret) System.out.println("⬇ Too High!");
            else {
                System.out.println("✅ Correct in " + attempts + " attempt(s)! 🎉");
                break;
            }
        }

        sc.close();
    }
}