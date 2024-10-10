package backend.academy;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.Scanner;
import java.util.StringJoiner;

public final class Game {
    private final PrintStream out;
    private final Scanner in;

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final int MAX_FOR_COMPLEXITY_CHOICE_INPUT = 4;
    private static final double FOR_RANDOM_BOOLEAN_VALUE = 0.5;
    private static final int MAX_FOR_CATEGORY_CHOICE_INPUT = 5;
    private static final int FOR_ANIMAL_CATEGORY_INPUT = 3;
    private static final int FOR_FLOWERS_CATEGORY_INPUT = 4;
    private static final int MIN_ATTEMPTS = 4;
    private static final int MAX_NORMAL_ATTEMPTS = 10;


    public Game(PrintStream out, InputStream in) {
        this.in = new Scanner(in, Charset.defaultCharset());
        this.out = out;
    }

    public boolean complexityChoice() {
        out.println("Выберете: обычная версия (1), сложная (2) или случайная (0) ?");
        int compChoice = 0;
        boolean input = true;
        while (input) {
            compChoice = in.nextInt();
            if (compChoice >= 0 && compChoice < MAX_FOR_COMPLEXITY_CHOICE_INPUT) {
                input = false;
            } else {
                out.println("Ошибка: введите цифру 1, 2 или 0 !");
            }
        }
        if (compChoice == 0) {
            return RANDOM.nextDouble() < FOR_RANDOM_BOOLEAN_VALUE;
        }
        return !(compChoice == 1);
    }

    public String wordChoice(boolean complexity) {
        out.print(new StringJoiner(System.lineSeparator())
            .add("Выберете категорию:")
            .add("0. Случайная")
            .add("1. Еда")
            .add("2. Напитки")
            .add("3. Животные")
            .add("4. Цветы").add("")
        );
        boolean input = true;
        int catChoice = 0;
        while (input) {
            catChoice = in.nextInt();
            if (catChoice >= 0 && catChoice < MAX_FOR_CATEGORY_CHOICE_INPUT) {
                input = false;
            } else {
                out.println("Ошибка: введите число от 0 до 5!");
            }
        }
        return getString(complexity, catChoice);
    }

    private static String getString(boolean complexity, int catChoice) {
        Category category = Category.FOOD;
        String word = null;
        Wordbook wordbook = new Wordbook(complexity);

        switch (catChoice) {
            case 2 -> category = Category.DRINKS;
            case FOR_ANIMAL_CATEGORY_INPUT -> category = Category.ANIMAL;
            case FOR_FLOWERS_CATEGORY_INPUT -> category = Category.FLOWERS;
            case 0 -> word = wordbook.getWord();
            default -> word = "zzz2";
        }
        if (word == null) {
            word = wordbook.getWord(category);
        }
        return word;
    }

    public int attemptsChoice() {
        out.println("Введите количество попыток (" + MIN_ATTEMPTS + " или больше):");
        int attempts = MIN_ATTEMPTS;
        boolean input = true;
        while (input) {
            attempts = in.nextInt();
            if (attempts >= MIN_ATTEMPTS) {
                if (attempts > MAX_NORMAL_ATTEMPTS) {
                    out.print(new StringJoiner(System.lineSeparator())
                        .add("Предупреждение: вы уверены, что вам нужно " + attempts + " попыток?")
                        .add("Рисунок виселицы может быть очень высоким. Лучше вводить число " + MAX_NORMAL_ATTEMPTS
                            + " или меньше!")
                        .add("Ввести другое число попыток (1) или оставить как есть (0) ?").add(""));
                    boolean thisInput = true;
                    int change;
                    while (thisInput) {
                        change = in.nextInt();
                        if (change == 1) {
                            thisInput = false;
                            out.println("Введите новое число попыток:");
                        } else if (change == 0) {
                            thisInput = false;
                            input = false;
                        } else {
                            out.println("Ошибка: введите число 1 или 0!");
                        }
                    }
                } else {
                    input = false;
                }
            } else {
                out.println("Ошибка: введите число " + MIN_ATTEMPTS + " или больше!");
            }
        }
        return attempts;
    }

    public void start(String word, int attempts) {
        Screen screen = new Screen(word, attempts);
        GameStructure gameStructure = new GameStructure(word, attempts);

        while (gameStructure.isGameRunning()) {
            screen.printGuessing(out);
            screen.printHangman(out);
            out.println("Введите букву:");
            char letter = '4';
            boolean input = true;
            while (input) {
                letter = in.next().toLowerCase().charAt(0);
                if (Character.isAlphabetic(letter)) {
                    input = false;
                } else {
                    out.println("Ошибка: введите букву!");
                }
            }
            if (gameStructure.checkLetter(letter)) {
                screen.guessed(letter);
            } else {
                screen.notGuessed();
            }
        }
        if (gameStructure.isAbleToPlay()) {
            out.println("Вы угадали --- слово: " + word + "!");
        } else {
            screen.printGuessing(out);
            screen.printHangman(out);
            out.println("Вы проиграли...");
        }
    }
}
