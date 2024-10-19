package backend.academy;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.Scanner;
import java.util.StringJoiner;

public class SelectingParameters {
    private final PrintStream out;
    private final Scanner in;

    public SelectingParameters(PrintStream out, InputStream in) {
        this.in = new Scanner(in, Charset.defaultCharset());
        this.out = out;
    }

    /* Ввод положительного целого числа */
    private int choice(int max, String errorMessage) {
        int result = -1;
        while (true) {
            if (in.hasNextInt()) {
                result = in.nextInt();
            } else if (in.nextLine().isEmpty()) {
                continue;
            }
            if (result >= 0 && result < max) {
                return result;
            } else {
                out.println(errorMessage);
            }
        }
    }

    public boolean complexityChoice() {
        out.println("Выберете: обычная версия [" + Values.FOR_NORMAL_COMPLEXITY_CHOICE_INPUT + "],"
            + " сложная [" + Values.FOR_HARD_COMPLEXITY_CHOICE_INPUT + "]"
            + " или случайная [" + Values.FOR_RANDOM_COMPLEXITY_CHOICE_INPUT + "]  ?");
        int compChoice = choice(Values.MAX_FOR_COMPLEXITY_CHOICE_INPUT,
            "Ошибка: введите цифру 1, 2 или 0!");

        if (compChoice == Values.FOR_RANDOM_COMPLEXITY_CHOICE_INPUT) {
            return Values.RANDOM.nextDouble() < Values.FOR_RANDOM_BOOLEAN_VALUE;
        }
        return !(compChoice == Values.FOR_NORMAL_COMPLEXITY_CHOICE_INPUT);
    }

    private int categoryChoice() {
        out.print(new StringJoiner(System.lineSeparator())
            .add("Выберете категорию:")
            .add(Values.FOR_RANDOM_CATEGORY_INPUT  + ". Случайная")
            .add(Values.FOR_FOOD_CATEGORY_INPUT    + ". Еда")
            .add(Values.FOR_DRINKS_CATEGORY_INPUT  + ". Напитки")
            .add(Values.FOR_ANIMAL_CATEGORY_INPUT  + ". Животные")
            .add(Values.FOR_FLOWERS_CATEGORY_INPUT + ". Цветы").add("")
        );

        return choice(Values.MAX_FOR_CATEGORY_CHOICE_INPUT, "Ошибка: введите "
            + Values.FOR_RANDOM_CATEGORY_INPUT + ", "
            + Values.FOR_FOOD_CATEGORY_INPUT + ", "
            + Values.FOR_DRINKS_CATEGORY_INPUT + ", "
            + Values.FOR_ANIMAL_CATEGORY_INPUT + " или  "
            + Values.FOR_FLOWERS_CATEGORY_INPUT + "!");
    }


    public String wordChoice(boolean complexity) {
        Category category = Category.FOOD;
        String word = null;
        Wordbook wordbook = new Wordbook(complexity);
        int catChoice = categoryChoice();

        if (catChoice != Values.FOR_FOOD_CATEGORY_INPUT) {
            switch (catChoice) {
                case Values.FOR_DRINKS_CATEGORY_INPUT  -> category = Category.DRINKS;
                case Values.FOR_ANIMAL_CATEGORY_INPUT  -> category = Category.ANIMAL;
                case Values.FOR_FLOWERS_CATEGORY_INPUT -> category = Category.FLOWERS;
                case Values.FOR_RANDOM_CATEGORY_INPUT  -> word = wordbook.getWord();
                default -> throw new AssertionError();
            }
        }
        if (word == null) {
            word = wordbook.getWord(category);
        }
        return word;
    }

    public int attemptsChoice() {
        out.println("Введите количество попыток (целое число, меньшее " + Values.MAX_ATTEMPTS + ")");
        int attempts;
        while (true) {
            attempts = choice(Values.MAX_ATTEMPTS,
                "Ошибка: введите положительное целое число меньшее " + Values.MAX_ATTEMPTS + "!");

            if (attempts > Values.MAX_NORMAL_ATTEMPTS) {
                out.print(new StringJoiner(System.lineSeparator())
                    .add("Предупреждение: вы уверены, что вам нужно " + attempts + " попыток?")
                    .add("Рисунок виселицы может быть очень высоким. Лучше вводить число " + Values.MAX_NORMAL_ATTEMPTS
                        + " или меньше!")
                    .add("Ввести другое число попыток [" + Values.FOR_CHANGE_ATTEMPTS_CHOICE_INPUT + "] "
                        + "или оставить как есть [" + Values.FOR_NOT_CHANGE_ATTEMPTS_CHOICE_INPUT + "] ?").add(""));

                int change = choice(Values.MAX_FOR_CHANGE_ATTEMPTS_CHOICE_INPUT, "Ошибка: введите число "
                    + Values.FOR_CHANGE_ATTEMPTS_CHOICE_INPUT + " или " + Values.FOR_NOT_CHANGE_ATTEMPTS_CHOICE_INPUT
                    + "!");
                if (change == Values.FOR_NOT_CHANGE_ATTEMPTS_CHOICE_INPUT) {
                    break;
                }
                out.println("Введите новое количество попыток:");
            } else {
                break;
            }
        }
        return attempts;
    }
}
