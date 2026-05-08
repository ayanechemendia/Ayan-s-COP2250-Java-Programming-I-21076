import java.util.*;
import java.io.*;
# Ayan Echemendia-Carranza's Wordle
// MODEL
class WordleModel {
    private String secretWord;
    private List<String> dictionary;

    public WordleModel(String filename) throws Exception {
        dictionary = loadWords(filename);
        secretWord = dictionary.get(new Random().nextInt(dictionary.size()));
    }

    private List<String> loadWords(String filename) throws Exception {
        List<String> words = new ArrayList<>();
        Scanner file = new Scanner(new File(filename));

        while (file.hasNext()) {
            String word = file.next().toLowerCase();

            // Only clean 4-letter words
            if (word.length() == 4 && word.matches("[a-zA-Z]+")) {
                words.add(word);
            }
        }

        file.close();
        return words;
    }

    public String getSecretWord() {
        return secretWord;
    }

    public boolean isValidWord(String guess) {
        return dictionary.contains(guess);
    }
}


// CONTROLLER
class WordleController {
    private WordleModel model;

    public WordleController(WordleModel model) {
        this.model = model;
    }

    public String checkGuess(String guess) {
        String secret = model.getSecretWord();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < 4; i++) {
            char g = guess.charAt(i);

            if (g == secret.charAt(i)) {
                result.append("🟩");
            } else if (secret.contains("" + g)) {
                result.append("🟨");
            } else {
                result.append("⬜");
            }
        }

        return result.toString();
    }
}


// MAIN GAME LOOP
public class WordleGame {
    public static void main(String[] args) {
        try {
            WordleModel model = new WordleModel("words.txt");
            WordleController controller = new WordleController(model);

            Scanner input = new Scanner(System.in);
            int attempts = 6;

            System.out.println("🧩 Welcome to 4-Letter Wordle!");
            System.out.println("You have 6 tries.\n");

            for (int i = 0; i < attempts; i++) {
                System.out.print("Enter guess: ");
                String guess = input.next().toLowerCase();

                if (guess.length() != 4 || !model.isValidWord(guess)) {
                    System.out.println("❌ Invalid word.\n");
                    i--;
                    continue;
                }

                String result = controller.checkGuess(guess);
                System.out.println(result + "\n");

                if (guess.equals(model.getSecretWord())) {
                    System.out.println("🎉 You win!");
                    return;
                }
            }

            System.out.println("💀 You lost! Word was: " + model.getSecretWord());

        } catch (Exception e) {
            System.out.println("Error loading dictionary file.");
        }
    }
}
