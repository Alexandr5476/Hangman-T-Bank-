package backend.academy;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;
import java.util.StringJoiner;

public final class Game {
    private final PrintStream out;
    private final Scanner in;

    public Game(PrintStream out, InputStream in){
        this.in = new Scanner(in);
        this.out = out;
    }

    public boolean complexityChoice () {
        out.println("Выберете: обычная версия (1), сложная (2) или случайная (0) ?");
        int compChoice = 0;
        boolean input = true;
        while (input) {
            compChoice = in.nextInt();
            if (compChoice >=0 && compChoice < 4) input = false;
            else out.println("Ошибка: введите цифру 1, 2 или 0 !");
        }
        if (compChoice == 0) return Math.random() < 0.5;
        return !(compChoice == 1);
    }

    public String wordChoice(boolean complexity){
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
            if (catChoice < 5 && catChoice >= 0) input = false;
            else out.println("Ошибка: введите число от 0 до 5!");
        }

        Category category = null;
        String word = null;
        Wordbook wordbook = new Wordbook(complexity);

        switch (catChoice){
            case 1 -> category = Category.FOOD;
            case 2 -> category = Category.DRINKS;
            case 3 -> category = Category.ANIMAL;
            case 4 -> category = Category.FLOWERS;
            case 0 -> word = wordbook.getWord();
        }
        if (word == null) word = wordbook.getWord(category);
        return word;
    }

    public int attemptsChoice () {
        out.println("Введите количество попыток (от 4 до 10):");
        int attempts = 4;
        boolean input = true;
        while (input){
            attempts = in.nextInt();
            if (attempts > 3) {
                if (attempts > 10){
                    out.print(new StringJoiner(System.lineSeparator())
                        .add("Предупреждение: вы уверены, что вам нужно " + attempts + " попыток?")
                        .add("Рисунок виселицы может быть очень высоким. Лучше вводить число меньше, чем 11.")
                        .add("Ввести другое число попыток (1) или оставить как есть (0) ?").add(""));
                    boolean thisInput = true;
                    int change;
                    while (thisInput) {
                        change = in.nextInt();
                        if (change == 1) {
                            thisInput = false;
                            out.println("Введите новое число попыток:");
                        }
                        else if (change == 0) {
                            thisInput = false;
                            input = false;
                        }
                        else out.println("Ошибка: введите число 1 или 0!");
                    }
                }
                else input = false;
            }
            else out.println("Ошибка: введите число от 4 до 10!");
        }
        return attempts;
    }

    public void start (String word, int attempts) {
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
                if (Character.isAlphabetic(letter)) input = false;
                else out.println("Ошибка: введите букву!");
            }
            if (gameStructure.checkLetter(letter)) screen.guessed(letter);
            else screen.notGuessed();
        }
        if (gameStructure.isAbleToPlay()){
            out.println("Вы угадали --- слово: " + word + "!");
        }
        else {
            screen.printGuessing(out);
            screen.printHangman(out);
            out.println("Вы проиграли...");
        }
    }
}
