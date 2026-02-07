package rutgers.edu.backend;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@RestController
@CrossOrigin(origins = "*")
public class GameController {

    private static final String[] wordList = {
        "demogorgan", "vecna", "hawkins", "eleven", 
        "upsidedown", "mindflayer", "portal", "gate", 
        "lab", "psychic", "bikes", "flicker", 
        "experiment", "basement", "radio"
    };

    private String currentWord = "";
    private long startTime = 0;
    private int attempts = 0;
    private static final int MAX_ATTEMPTS = 5;

    @GetMapping("/api/newgame")
    public Map<String, Object> newGame() {
        int num = (int)(Math.random() * wordList.length);
        currentWord = wordList[num];
        
        String scrambled = scrambleWord(currentWord);
        while (scrambled.equals(currentWord)) {
            scrambled = scrambleWord(currentWord);
        }
        
        startTime = System.currentTimeMillis();
        attempts = 0;  // Reset attempts for new game
        
        Map<String, Object> response = new HashMap<>();
        response.put("scrambledWord", scrambled);
        response.put("maxAttempts", MAX_ATTEMPTS);
        return response;
    }

    @PostMapping("/api/checkanswer")
    public Map<String, Object> checkAnswer(@RequestBody Map<String, String> request) {
        String userGuess = request.get("guess").toLowerCase();
        attempts++;  // Increment attempts
        
        long endTime = System.currentTimeMillis();
        long elapsedSeconds = (endTime - startTime) / 1000;
        
        boolean correct = userGuess.equals(currentWord.toLowerCase());
        
        String rating = "";
        if (correct) {
            int wordLength = currentWord.length();
            long excellentTime = wordLength * 2;
            long averageTime = wordLength * 4;
            
            if (elapsedSeconds <= excellentTime) {
                rating = "EXCELLENT! Outstanding cognitive processing speed! 🧠";
            } else if (elapsedSeconds <= averageTime) {
                rating = "GOOD! You're performing at average cognitive speed. 👍";
            } else {
                rating = "KEEP PRACTICING! Regular brain training improves processing speed. 💪";
            }
        }
        
        Map<String, Object> response = new HashMap<>();
        response.put("correct", correct);
        response.put("correctWord", currentWord);
        response.put("timeSeconds", elapsedSeconds);
        response.put("rating", rating);
        response.put("attempts", attempts);
        response.put("maxAttempts", MAX_ATTEMPTS);
        
        return response;
    }

    private String scrambleWord(String word) {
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
}