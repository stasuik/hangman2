import java.util.Scanner;
import java.util.Random;
public class TheHangman {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in, "CP866");
    System.out.println("Начать игру?");
    String answer = sc.nextLine();
    Game(answer);
    }

    public static String getRandomWord(String[] words) {
        Random random = new Random();
        int index = random.nextInt(words.length);
        return words[index];
    }

    public static char[] getGuessedWord(String word) {
        int wordLen = word.length();
        char[] guessed = new char[wordLen];
        for (int i = 0; i < wordLen; i++) {
            guessed[i] = '_';
        }
        return guessed;
    }

    public static boolean isLetterIn(char letter, String word) {
        boolean isIn = false;
        for (int i = 0; i < word.length() && isIn == False; i++) {
            if (letter == word.charAt(i)) {
                isIn = true;
            }
        }
    }

    public static char[] lettersReviewer(char letter, String word, char[] guessed) {
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == letter) {
                guessed[i] = letter;
            }
        }
        return guessed;
    }

    public static void showGuessed(guessed) {
        for (int i = 0; i < guessed.length; i++) {
            System.out.print(guessed[i] + "_");
        }
        System.out.print("\n");
    }

    public static char getLetter() {
        System.out.println("Введите букву:");
        char letter = sc.next().charAt(0);
        return letter;
    }

    public static boolean isWordGuessed(String word, char[] guessed) {
        boolean isGuess = true;
        for (int i = 0; i < guessed.length && isGuess == true; i++) {
            if (!guessed[i] == word.charAt(i)) {
                isGuess = false;
            }
        }
        return isGuess;
    }

    public static String Game(String answer) {
        while (answer.equals("да")) {
            String word = getRandomWord(^^^);
            char[] guessed = getGuessedWord(word);
            boolean isGuess = false;
            for (int tries = 0; tries < 6 && isGuess == false;) {
                char letter = getLetter();
                guessed = lettersReviewer(letter, word, guessed);
                boolean isIn = isLetterIn(letter, word);
                if (!isIn) {
                    tries++;
                }
                showGuessed(guessed);
                HangmanStage.showStage(i);
                isGuess = isWordGuessed(word, guessed);
            }
            if (isGuess) {
                System.out.println("Вы выиграли, слово было " + word);
            }
            else {
                System.out.println("Вы проиграли, слово было " + word);
            }
            System.out.println("Хотите сыграть еще раз?");
            answer = sc.nextLine();
        }
    }
}