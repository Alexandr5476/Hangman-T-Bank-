package backend.academy;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import static backend.academy.Values.INDEX_OF_BODY_OR_ROPE;

public final class HangmanPicture {
    private int stepNumber;
    private int currentStrIndexOfPicture;
    private final ArrayList<String> picture;
    private final String[] partsOfHangmanPicture = {
            "    /   \\",          // Нижняя часть ног
            "     / \\",           // Верхняя часть ног
            "      |",             // Может быть и туловищем, и верёвкой
            "     /|\\",           // Руки
            "     \u202F\u202F☹", // Голова (и короткие пробелы, чтобы лучше смотрелось)
        };

    public HangmanPicture(int attempts) {
        this.stepNumber = Math.max(attempts, partsOfHangmanPicture.length);
        currentStrIndexOfPicture = 1;
        picture = new ArrayList<>(Arrays.asList(" _________", " |/"));
        for (int i = 0; i < stepNumber; ++i) {
            picture.add(" | ");
        }
        picture.add("╱|╲");
    }

    public void update() {
        int partOfPictureNum;
        /* Если мы ещё не начали рисовать самого человечка, и рисуем верёвку */
        if (stepNumber > partsOfHangmanPicture.length) {
            partOfPictureNum = INDEX_OF_BODY_OR_ROPE; // То добавляемый на картинку элемент --- это верёвка
        } else { // Если мы уже рисуем человечка
            /* То добавляемый на картинку элемент --- соответствующая шагу часть человечка */
            partOfPictureNum = stepNumber - 1;
        }
        picture.set(currentStrIndexOfPicture, picture.get(currentStrIndexOfPicture)
            + partsOfHangmanPicture[partOfPictureNum]);
        --stepNumber;
        ++currentStrIndexOfPicture;
    }

    public void draw(PrintStream out) {
        for (String str: picture) {
            out.println(str);
        }
    }
}
