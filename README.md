# The Classic Hangman in Java

## Description
The Classic Hangman is a console based mini-game, where you have six tries to guess a word. The words are randomly chosen from a group of words, and depending on the word that the computer chooses, blanks are created depending on how many letter letters the chosen word has. The player has to guess each letter one by one.

## Features
- Really simple ASCII Hangman drawing, that starts showing upon wrong guesses.
- Win/Lose console prompt.
- The player can add the desired words, by simply going to 'words.txt' in the project folder and typing the wanted words. 


## Project Structure

    Class-Hangman-Java/
    ├── src/
    │   └── TheGame.java
    └── words.txt

- `TheGame.java`: Main game file, which contains the main game class and methods related to it (reads the word list, runs the guessing loop, draws the hangman).
- `words.txt`: The words list, adjustable by the player when needed.





## Installtion
You need Java and Java Development Kit installed. This project was written in **JDK Version 21**, therfore, it is what I recommend.

1. Download the project folder.
2. Make sure `words.txt` is in the main project folder, next to `src`. It's the list the game picks words from, one word per line, all lowercase.
3. Open the project in your preferred IDE (I personally used IntelliJ) and then compile and run!






