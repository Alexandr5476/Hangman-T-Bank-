package backend.academy;

import java.security.SecureRandom;

public final class Values {
    private Values() {}

    public static final SecureRandom RANDOM = new SecureRandom();

    public static final int FOR_NORMAL_COMPLEXITY_CHOICE_INPUT = 1;
    public static final int FOR_HARD_COMPLEXITY_CHOICE_INPUT = 2;
    public static final int FOR_RANDOM_COMPLEXITY_CHOICE_INPUT = 0;
    public static final int MAX_FOR_COMPLEXITY_CHOICE_INPUT = 3;
    public static final double FOR_RANDOM_BOOLEAN_VALUE = 0.5;

    public static final int FOR_RANDOM_CATEGORY_INPUT = 0;
    public static final int FOR_FOOD_CATEGORY_INPUT = 1;
    public static final int FOR_DRINKS_CATEGORY_INPUT = 2;
    public static final int FOR_ANIMAL_CATEGORY_INPUT = 3;
    public static final int FOR_FLOWERS_CATEGORY_INPUT = 4;
    public static final int MAX_FOR_CATEGORY_CHOICE_INPUT = 5;

    public static final int MAX_ATTEMPTS = 20;
    public static final int MAX_NORMAL_ATTEMPTS = 10;
    public static final int FOR_CHANGE_ATTEMPTS_CHOICE_INPUT = 0;
    public static final int FOR_NOT_CHANGE_ATTEMPTS_CHOICE_INPUT = 1;
    public static final int MAX_FOR_CHANGE_ATTEMPTS_CHOICE_INPUT = 2;

    public static final int INDEX_OF_BODY_OR_ROPE = 2;

    public static final int DIFFERENCE_BETWEEN_STEPS_AND_ATTEMPTS = 2;
    public static final int SMALL_QUANTITY_ATTEMPTS = 2;
    public static final int SUFFICIENT_QUANTITY_ATTEMPTS = 3;
    public static final int NORMAL_QUANTITY_ATTEMPTS = 6;

    public static final int NORMAL_WORD_LENGTH = 15;

}
