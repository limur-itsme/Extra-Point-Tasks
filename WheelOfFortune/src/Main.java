import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String[] words = {"FOREST", "BANANA", "PLANET", "COFFEE", "DRAGON", "CASTLE", "FUNCTION"};
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        String secretWord = words[random.nextInt(words.length)].toUpperCase();
        boolean[] revealed = new boolean[secretWord.length()];
        int attempts = 6;
        int score = 0;
        String usedLetters = "";
        boolean won = false;
        while (attempts > 0) {
            String displayWord = buildDisplayWord(secretWord, revealed);
            if (isWordRevealed(revealed)) {
                won = true;
                break;
            }
            System.out.println("\nWord: " + displayWord);
            System.out.println("Score: " + score + " | Wrong attempts left: " + attempts);
            System.out.print("Guess (A-Z or full word): ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.isEmpty()) {
                System.out.println("Invalid input. Enter a letter A-Z or the full word.");
                continue;
            }
            if (input.length() > 1) {
                if (input.equals(secretWord)) {
                    for (int i = 0; i < revealed.length; i++) {
                        if (!revealed[i]) {
                            revealed[i] = true;
                            score += 10;
                        }
                    }
                    won = true;
                    break;
                } else {
                    System.out.println("Not the right word! Try again.");
                    continue;
                }
            }
            char guess = input.charAt(0);
            if (guess < 'A' || guess > 'Z') {
                System.out.println("Invalid input. Please enter one letter from A to Z.");
                continue;
            }

            String guessStr = String.valueOf(guess);
            if (usedLetters.contains(guessStr)) {
                System.out.println("You already guessed '" + guess + "'. No points or attempts lost.");
                continue;
            }
            usedLetters += guessStr;
            int newlyRevealed = 0;
            for (int i = 0; i < secretWord.length(); i++) {
                if (!revealed[i] && secretWord.charAt(i) == guess) {
                    revealed[i] = true;
                    newlyRevealed++;
                }
            }
            if (newlyRevealed > 0) {
                int earned = newlyRevealed * 10;
                score += earned;
                System.out.println("Good guess! Revealed " + newlyRevealed + " position(s), +" + earned + " points.");
            } else {
                attempts--;
                System.out.println("Wrong letter! Remaining wrong attempts: " + attempts);
            }
        }
        if (!won && isWordRevealed(revealed)) {
            won = true;
        }
        System.out.println("\n=== Game Over ===");
        System.out.println("Word: " + secretWord);
        System.out.println("Final Score: " + score);
        if (won) {
            System.out.println("Result: You won!");
        } else {
            System.out.println("Result: You lost (6 wrong attempts used).");
        }
    }
    public static String buildDisplayWord(String secretWord, boolean[] revealed) {
        String result = "";
        for (int i = 0; i < secretWord.length(); i++) {
            if (revealed[i]) {
                result += secretWord.charAt(i);
            } else {
                result += "_";
            }
            if (i < secretWord.length() - 1) {
                result += " ";
            }
        }
        return result;
    }
    public static boolean isWordRevealed(boolean[] revealed) {
        for (int i = 0; i < revealed.length; i++) {
            if (!revealed[i]) {
                return false;
            }
        }
        return true;
    }
}