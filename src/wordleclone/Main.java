/*
 * Developer:       Ian Jung
 * Date:            14 September 2025
 *                  
 * Description:     Java recreation of Wordle
 */

package wordle_clone;

import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Main {

    private static final String[] WORDS = {
        "HOUSE", "CHAIR", "SHAPE", "SNAKE", 
        "ROUND", "ORBIT", "WASTE", "DRAIN", 
        "WATER", "AUDIO", "THROW", "CLIMB",
        "TRAIN", "ABOVE", "ZEBRA", "QUEST"
    };

    private static final int MAX_ATTEMPTS = 6;
    private static final int WORD_LENGTH = 5;

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String secretWord = WORDS[ThreadLocalRandom.current().nextInt(WORDS.length)];

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print("\nAttempt " + attempt + ": ");
            String guess = scanner.nextLine().toUpperCase();

            if (guess.length() != WORD_LENGTH) {
                System.out.println("Please enter a 5-letter word.");
                attempt--;
                continue;
            }

            if (guess.equals(secretWord)) {
                System.out.println("Congratulations! You guessed the word: " + secretWord);
                return;
            }

            String feedback = getFeedback(secretWord, guess);
            System.out.println("Your Answer: " + feedback);
        }

        System.out.println("\nOut of attempts! The word was: " + secretWord);
    }

    private static String getFeedback(String secret, String guess) {
        char[] feedback = new char[WORD_LENGTH];
        boolean[] matched = new boolean[WORD_LENGTH];

        for (int i = 0; i < WORD_LENGTH; i++) {
            if (guess.charAt(i) == secret.charAt(i)) {
                feedback[i] = 'G';
                matched[i] = true;
            }
        }

        for (int i = 0; i < WORD_LENGTH; i++) {
            if (feedback[i] == 'G') continue;

            boolean found = false;
            for (int j = 0; j < WORD_LENGTH; j++) {
                if (!matched[j] && guess.charAt(i) == secret.charAt(j)) {
                    found = true;
                    matched[j] = true;
                    break;
                }
            }
            feedback[i] = found ? 'Y' : '-';
        }

        return new String(feedback);
    }
}

