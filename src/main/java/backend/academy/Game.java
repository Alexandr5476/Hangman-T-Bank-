package backend.academy;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.Scanner;

public final class Game {
    private final PrintStream out;
    private final Scanner in;

    public Game(PrintStream out, InputStream in) {
        this.in = new Scanner(in, Charset.defaultCharset());
        this.out = out;
    }

    /* Ввод буквы, проверка на то, что это одна буква и перевод в маленький регистр */
    public char letterInput() {
        String result = "no";
        while (true) {
            if (in.hasNext()) {
                result = in.next();
            } else if (in.nextLine().isEmpty()) {
                continue;
            }
            if (result.length() == 1 && Character.isAlphabetic(result.charAt(0))) {
                return result.toLowerCase().charAt(0);
            } else {
                out.println("Ошибка: введите букву!");
            }
        }
    }

    public void start(String word, int attempts) {
        GameStructure gameStructure = new GameStructure(word, attempts);
        out.println(word);

        while (gameStructure.isGameRunning()) {
            gameStructure.printGuessing(out);
            gameStructure.printHangman(out);
            out.println("Введите букву:");
            /* Принимает букву, проверяет, что введена одна буква и переводит её в маленький регистр */
            char letter = letterInput();

            gameStructure.checkLetter(letter); // Только проверяет, подходит ли буква в слово

        }
        if (gameStructure.isAbleToPlay()) {
            out.println("Вы угадали --- слово: " + word + "!");
        } else {
            gameStructure.printGuessing(out);
            gameStructure.printHangman(out);
            out.println("Вы проиграли...");
        }
    }
}
