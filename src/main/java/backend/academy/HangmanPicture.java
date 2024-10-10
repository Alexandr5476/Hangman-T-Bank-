package backend.academy;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;

public final class HangmanPicture {
    private int stepNumber;
    private int index;
    private final ArrayList<String> picture;
    private static final String REPEATING_STR = "      |";
    private final String[] parts =
        {"    /   \\",  "     / \\", REPEATING_STR, "     /|\\", "     \u202F\u202F☹", REPEATING_STR};

    public HangmanPicture(int attempts) {
        this.stepNumber = Math.max(attempts, parts.length);
        index = 1;
        picture = new ArrayList<>(Arrays.asList(" _________", " |/"));
        for (int i = 0; i < stepNumber; ++i) {
            picture.add(" | ");
        }
        picture.add("╱|╲");
    }

    public void update() {
        int strNum;
        if (stepNumber > parts.length - 1) {
            strNum = parts.length - 1;
        } else {
            strNum = stepNumber - 1;
        }
        picture.set(index, picture.get(index) + parts[strNum]);
        --stepNumber;
        ++index;
    }

    public void draw(PrintStream out) {
        for (String str: picture) {
            out.println(str);
        }
    }
}
