package rutgers.edu.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Random;
import java.util.Scanner;

@SpringBootApplication
public class BackendApplication {

public static String randomWord(){
        String[] wordList = {"demogorgan", "vecna", "hawkins", "eleven", "vecna","upsidedown", "mindflayer", "portal", "gate", "lab", "psychic", "bikes", "flicker", "experiment", "basement", "radio"};
        int num = (int)(Math.random() * wordList.length);
        String word = wordList[num];
	    return word; 
}

    public static String scrambleWord(String word){
        char[] letters = word.toCharArray();
        Random rand = new Random();
        for(int i = 0; i < letters.length; i++) {
            int j = rand.nextInt(letters.length);
            char temp = letters[i];
            letters[i] = letters[j];
            letters[j] = temp;
        }
        return new String(letters);
    }

    public static void game(){
        Scanner scanner = new Scanner(System.in); 
        String word = randomWord(); 
        String scrambled = scrambleWord(word);

        System.out. println("Unscramble the word: " + scrambled);

        int maxGuesses = 5;
        boolean guessedCorrectly = false;

        //start time
        long startTime = System.currentTimeMillis();

        for(int attempt = 1; attempt <= maxGuesses; attempt++){
            System.out.println("Guess: " + attempt + " of " + maxGuesses); 
            String guess = scanner.nextLine().toUpperCase(); 

            if(guess.equals(word.toUpperCase())){
                guessedCorrectly = true; 
                System.out.println("Correct! You got it on attempt: " + attempt); 
                break;
            }
            else{
                System.out.println("Wrong!"); 
            }

        }

        long endTime = System.currentTimeMillis();
        long elapsedSeconds = (endTime - startTime) / 1000; 

        long minutes = elapsedSeconds / 60;
        long seconds = elapsedSeconds % 60;

        if(!guessedCorrectly){
	        System.out.println("The correct word was: " + word); 
        }

        System.out.printf("Time taken: %d:%02d%n", minutes, seconds); 
    }

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}
}
