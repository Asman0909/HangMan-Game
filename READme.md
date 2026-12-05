
# Hangman Game

##  Information
- Name: Toktaliev Asman
- Project: Hangman Game
- Group: SCA-25C
- Programming Language: Java

##  Project Overview
Hangman Game is a simple word guessing game developed using Java.
The player must guess a hidden word by entering letters.
The player has 6 attempts to guess the correct word.
Words are randomly selected from a text file.

##  Technologies Used
- Java 
- IntelliJ IDEA
- GitHub

## Main Features
- Random word selection.
- Hidden word display.
- Letter checking.
- Six attempts.
- Progress indicator.
- Win and lose conditions.
- Play again option.
- Save results to a file.

##  Project Structure
- Main.java - main game code.
- words.txt - list of words.
- results.txt - saved game results.
- tests/input - input test files.
- tests/output - expected output files.

##  Methods
The project contains 12 methods:

1. main()
2. playGame()
3. readWords()
4. getRandomWord()
5. getLetter()
6. checkLetter()
7. updateWord()
8. showWord()
9. isWordGuessed()
10. showAttempts()
11. showGuessedLetters()
12. showProgress()
13. saveResult()

## Algorithms and Data Structures
- Array: stores hidden letters.
- ArrayList: stores guessed letters.
- Random: selects a random word.
- String methods: process and check letters.
- FileReader: reads words from a file.
- FileWriter: saves game results.

## How to Run
1. Open the project in IntelliJ IDEA.
2. Open Main.java.
3. Make sure data/words.txt exists.
4. Click Run.
5. Enter letters to guess the word.

## Testing
The project includes 10 test cases.

Tests cover:
- Correct letters.
- Incorrect letters.
- Winning.
- Losing.

## Challenges
- Reading words from files.
- Checking user input.
- Updating hidden letters.
- Tracking remaining attempts.
- Saving results.

## Future Improvements
- Add difficulty levels.
- Add more words.
- Add word categories.
- Create a graphical interface.


## Screenshots

### Game

![Game Screenshot](screenshots/game.png)

### Winning

![Win Screenshot](screenshots/win.png)

### Game Results

![Results Screenshot](screenshots/results.png)


# This is the code I learned for the first time


**1. Random**

```java
Random random = new Random();
return words.get(random.nextInt(words.size()));
```

**2. throws IOException**

```java
public static String getRandomWord() throws IOException {
    ArrayList<String> words = readWords();
    return words.get(new Random().nextInt(words.size()));
}
```

**3. BufferedReader**

```java
BufferedReader reader = new BufferedReader(
    new FileReader("data/words.txt")
);

String line;

while ((line = reader.readLine()) != null) {
    words.add(line);
}

reader.close();
```

**4. FileWriter**

```java
FileWriter writer = new FileWriter("data/results.txt", true);
writer.write("Result: WON\n");
writer.close();
```

**5. try-catch**

```java
try {
    playGame();
} catch (IOException e) {
    System.out.println("Error: " + e.getMessage());
}
```

**6. Arrays.fill()**

```java
hiddenWord = new char[word.length()];
Arrays.fill(hiddenWord, '_');


```


## Project Links

- **Presentation:** [Hangman Game Presentation](https://canva.link/g9t7m9328mvci6h)
- **Video Recording:
