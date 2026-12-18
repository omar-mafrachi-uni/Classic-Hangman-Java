import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;


public class TheGame {
    public static void main(String[] args) {


       String filePath = "words.txt";
       ArrayList<String> words = new ArrayList<>();

       try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
           String line;
           while((line = reader.readLine()) != null){
               words.add(line.trim());

           }



       }
       catch (FileNotFoundException e){
           System.out.println("Could not find file");

       }
       catch(IOException e){
           System.out.println("There is an error!");
       }

       Random random = new Random();

       String word = words.get(random.nextInt(words.size()));









        Scanner userInput = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuess = 0;

        for (int i = 0; i < word.length(); i++) {
            wordState.add('_');
        }

        System.out.println("==================================");

        System.out.println("  WELCOME TO MY JAVA MINI-GAME!   ");

        System.out.println("==================================");

        while(wrongGuess < 6) {

            System.out.print(basedOnGuess_ReturnHangman(wrongGuess));

            System.out.println("The word is: ");
            for (char character : wordState) {
                System.out.println(character + " ");
            }
            System.out.println();

            System.out.print("Guess a letter, don´t be shy: ");
            char guess = userInput.next().toLowerCase().charAt(0);

            if(word.indexOf(guess) >= 0) {
                System.out.println("Your guess was correct!");
                for (int i = 0; i < word.length(); i++) {
                    if(word.charAt(i) == guess){
                        wordState.set(i, guess);
                    }

                }
                if(!wordState.contains('_')) {
                    System.out.println(basedOnGuess_ReturnHangman(wrongGuess));
                    System.out.println("Correct! You won!");
                    System.out.println("The word was: " + word);
                    break;
                }



            }
            else {
                wrongGuess++;
                System.out.println("Wrong guess :(");
            }

        }
        if(wrongGuess >= 6){
            System.out.println(basedOnGuess_ReturnHangman(wrongGuess));
            System.out.println("GAME OVER!");
            System.out.println("The word was: "+ word);


        }




        userInput.close();



    }







































    static String basedOnGuess_ReturnHangman(int wrongGuess) {

        return switch (wrongGuess) {
            case 0 -> """
                    
                    
                    
                    """;
            case 1 -> """
                     o
                    
                    
                    """;
            case 2-> """
                     o
                     |
                    
                    """;
            case 3 -> """
                     o
                    /|
                    
                    """;
            case 4 -> """
                     o
                    /|\\
                    
                    """;
            case 5 -> """
                     o
                    /|\\
                    / 
                    """;
            case 6 -> """
                     o
                    /|\\
                    / \\
                    """;
            default -> " ";

        };

    }


}



