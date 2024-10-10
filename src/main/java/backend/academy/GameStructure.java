package backend.academy;

import java.util.ArrayList;

public final class GameStructure {
    final String word;
    final int numberOfLetter;
    final ArrayList<Character> guessedLetters;
    int attempts;

    public GameStructure(String word, int attempts) {
        guessedLetters = new ArrayList<>();
        this.word = word;
        this.attempts = attempts;
        numberOfLetter = (int) word.chars().distinct().count();
    }

    public boolean checkLetter(char letter) {
        if (word.contains(String.valueOf(letter))) {
            if (!guessedLetters.contains(letter)) {
                guessedLetters.add(letter);
            }
         return true;
        }
        --attempts;
        return false;
    }

    public boolean isAbleToPlay() {
        return attempts != 0;
    }

    public boolean isGameRunning() {
        return guessedLetters.size() != numberOfLetter && isAbleToPlay();
    }
}
