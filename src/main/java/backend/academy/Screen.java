package backend.academy;

import java.io.PrintStream;
import java.util.Arrays;

public final class Screen {
    private final char[] guessingProcess;
    private final String word;
    private int attempts;
    private final HangmanPicture picture;

    private static final int SMALL_QUANTITY_ATTEMPTS = 4;

    public Screen(String word, int attempts) {
        this.attempts = attempts;
        this.word = word;
        picture = new HangmanPicture(attempts + 2);
        guessingProcess = new char[word.length()];
        Arrays.fill(guessingProcess, '_');
    }

    public void guessed(char letter) {
        for (int i = 0; i < word.length(); ++i) {
            if (word.charAt(i) == letter) {
                guessingProcess[i] = letter;
            }
        }
    }

    public void notGuessed() {
        if (attempts < SMALL_QUANTITY_ATTEMPTS) {
            picture.update();
        }
        picture.update();
        --attempts;
    }

    public void printHangman(PrintStream out) {
        picture.draw(out);
    }

    public void printGuessing(PrintStream out) {
        out.println(new String(guessingProcess));
    }
}
