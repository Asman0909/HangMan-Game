
import java.io.*;
import java.util.*;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static String word;
    static char[] hiddenWord;

    static ArrayList<Character> guessedLetters =
            new ArrayList<>();

    static int attempts = 6;

    public static void main(String[] args) {

        System.out.println("=========================");
        System.out.println("       HANGMAN GAME");
        System.out.println("=========================");

        while (true) {

            try {
                playGame();

                System.out.print("\nPlay again? (yes/no): ");

                String answer = scanner.nextLine().trim();

                if (!answer.equalsIgnoreCase("yes")) {
                    break;
                }

            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
                break;
            }
        }

        System.out.println("\nThanks for playing!");
        scanner.close();
    }

    // 1. Start game
    public static void playGame() throws IOException {

        attempts = 6;
        guessedLetters.clear();

        word = getRandomWord();

        hiddenWord = new char[word.length()];
        Arrays.fill(hiddenWord, '_');

        System.out.println("\nGuess the hidden word!");

        while (attempts > 0 && !isWordGuessed()) {

            showWord();
            showAttempts();
            showProgress();
            showGuessedLetters();

            char letter = getLetter();

            if (guessedLetters.contains(letter)) {
                System.out.println(
                        "You already used this letter!");
                continue;
            }

            guessedLetters.add(letter);

            if (checkLetter(letter)) {

                System.out.println("Correct!");

                updateWord(letter);

            } else {

                System.out.println("Wrong!");
                attempts--;
            }
        }

        showWord();

        if (isWordGuessed()) {
            System.out.println("\nCongratulations! You won!");
        } else {
            System.out.println("\nGame over! You lost!");
            System.out.println("The word was: " + word);
        }

        saveResult();
    }

    // 2. Read words from file
    public static ArrayList<String> readWords()
            throws IOException {

        ArrayList<String> words = new ArrayList<>();

        BufferedReader reader = new BufferedReader(
                new FileReader("data/words.txt")
        );

        String line;

        while ((line = reader.readLine()) != null) {

            line = line.trim().toUpperCase();

            if (line.matches("[A-Z]+")) {
                words.add(line);
            }
        }

        reader.close();

        if (words.isEmpty()) {
            throw new IOException("No words in file!");
        }

        return words;
    }

    // 3. Choose random word
    public static String getRandomWord()
            throws IOException {

        ArrayList<String> words = readWords();

        Random random = new Random();

        return words.get(random.nextInt(words.size()));
    }

    // 4. Get letter from player
    public static char getLetter() {

        while (true) {

            System.out.print("Enter a letter: ");

            String input = scanner.nextLine()
                    .trim().toUpperCase();

            if (input.length() == 1 &&
                    input.matches("[A-Z]")) {

                return input.charAt(0);
            }

            System.out.println("Please enter one letter!");
        }
    }

    // 5. Check letter
    public static boolean checkLetter(char letter) {

        return word.contains(String.valueOf(letter));
    }

    // 6. Update hidden word
    public static void updateWord(char letter) {

        for (int i = 0; i < word.length(); i++) {

            if (word.charAt(i) == letter) {
                hiddenWord[i] = letter;
            }
        }
    }

    // 7. Show hidden word
    public static void showWord() {

        System.out.print("\nWord: ");

        for (char letter : hiddenWord) {
            System.out.print(letter + " ");
        }

        System.out.println();
    }

    // 8. Check if player won
    public static boolean isWordGuessed() {

        for (char letter : hiddenWord) {

            if (letter == '_') {
                return false;
            }
        }

        return true;
    }

    // 9. Show attempts
    public static void showAttempts() {

        System.out.println("Attempts left: " + attempts);
    }

    // 10. Show guessed letters
    public static void showGuessedLetters() {

        System.out.println("Guessed letters: " + guessedLetters);
    }

    // 11. Show game progress
    public static void showProgress() {

        System.out.print("Progress: [");

        for (int i = 0; i < 6; i++) {

            if (i < 6 - attempts) {
                System.out.print("#");
            } else {
                System.out.print("-");
            }
        }

        System.out.println("] " + (6 - attempts) + "/6");
    }

    // 12. Save game results to file
    public static void saveResult() {

        String result;

        if (isWordGuessed()) {
            result = "WON";
        } else {
            result = "LOST";
        }

        try (FileWriter writer =
                     new FileWriter("data/results.txt", true)) {

            writer.write("========== GAME RESULT ==========\n");
            writer.write("Word: " + word + "\n");
            writer.write("Result: " + result + "\n");
            writer.write("Attempts left: " + attempts + "\n");
            writer.write("=================================\n\n");


        } catch (IOException e) {

            System.out.println("Error saving results: " + e.getMessage());
        }
    }
}
