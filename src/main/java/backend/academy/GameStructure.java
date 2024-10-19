package backend.academy;

import java.io.PrintStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public final class GameStructure {
    private final int numberOfLetter;
    private final int attempts;
    private int remainingAttempts;
    private final char[] guessingProcess;
    private final String word;
    private final Set<Character> guessedLetters;
    private final Set<Character> incorrectLetters;
    private final HangmanPicture picture;

    public GameStructure(String word, int attempts) {
        this.word = word;
        this.attempts = attempts;
        this.remainingAttempts = attempts;

        guessedLetters = new HashSet<>();
        incorrectLetters = new HashSet<>();

        picture = new HangmanPicture(Math.max(attempts + Values.DIFFERENCE_BETWEEN_STEPS_AND_ATTEMPTS,
            Values.NORMAL_QUANTITY_ATTEMPTS));

        numberOfLetter = (int) word.chars().distinct().count();

        guessingProcess = new char[word.length()];
        Arrays.fill(guessingProcess, '_');
    }

    /* Замена '_' на угаданную букву */
    private void guessed(char letter) {
        for (int i = 0; i < word.length(); ++i) {
            if (word.charAt(i) == letter) {
                guessingProcess[i] = letter;
            }
        }
    }

    /* Обновление картинки */
    private void notGuessed() {
        /* Если попыток было достаточно большое количество, то просто обновляем картинку по одному шагу */
        if (attempts > Values.SUFFICIENT_QUANTITY_ATTEMPTS) {
            picture.update();
            /* Последние 2 попытки по 2 шага (просто так, чтобы было больше понятно, что рисуется тело и ноги) */
            if (remainingAttempts < Values.SMALL_QUANTITY_ATTEMPTS) {
                picture.update();
            }
        /* Если изначально было маленькое количество попыток,
         * то картинку нужно обновлять быстрее --- по несколько шагов за один раз
         */
        } else {
            for (int i = 0; i < Values.NORMAL_QUANTITY_ATTEMPTS / attempts; ++i) {
                picture.update();
            }
        }
    }

    private boolean isLetterInWord(char letter) {
        if (word.contains(String.valueOf(letter))) {
            guessedLetters.add(letter);
            return true;
        }
        return false;
    }

    /* Проверяет, содержится ли буква в слове и вызывает guessed или notGuessed.
     * Проверка того, что пользователь вводит одну букву и перевод её в маленький регистр,
     * делается сразу после ввода.
     */
    public boolean checkLetter(char letter) {
        if (isLetterInWord(letter)) {
            guessed(letter); // Обновление угаданной части слова
            return true;
        }
        if (incorrectLetters.add(letter)) { // Только если эта буква не была проверена раньше, то
            --remainingAttempts; // Уменьшаем количество оставшихся попыток и
            notGuessed(); // Обновляем рисунок человечка

        }
        return false;
    }

    public void printHangman(PrintStream out) {
        picture.draw(out);
    }

    public void printGuessing(PrintStream out) {
        out.println(new String(guessingProcess));
    }

    public boolean isAbleToPlay() {
        return remainingAttempts != 0;
    }

    public boolean isGameRunning() {
        return guessedLetters.size() != numberOfLetter && isAbleToPlay();
    }
}
