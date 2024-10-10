package backend.academy;

import java.security.SecureRandom;
import java.util.EnumMap;
import java.util.Map;

public final class Wordbook {
    private final Map<Category, String[]> words;
    private static final SecureRandom RANDOM = new SecureRandom();

    public Wordbook(boolean complexity) {
        words = new EnumMap<>(Category.class);
        if (complexity) {
            words.put(Category.FOOD, new String[] {
                "макароны", "фунчоза", "конфета", "винегрет"});
            words.put(Category.DRINKS, new String[] {
                "коктейль", "капучино", "ряженка"});
            words.put(Category.ANIMAL, new String[] {
                "обезьяна", "динозавр", "куница", "росомаха", "барсук"});
            words.put(Category.FLOWERS, new String[] {
                "ромашка", "хризантема", "альстромерия", "подсолнух", "гвоздика"});
        } else {
            words.put(Category.FOOD, new String[] {
                "печенье", "пицца", "кукуруза", "пирог"});
            words.put(Category.DRINKS, new String[] {
                "молоко", "кефир", "латте", "сливки"});
            words.put(Category.ANIMAL, new String[] {
                "белка", "кабан", "хомяк", "мышка"});
            words.put(Category.FLOWERS, new String[] {
                "лилия", "пион", "лютик", "тюльпан"});
        }
    }

    public String getWord(Category category) {
        String[] wordList = words.get(category);
        return wordList[RANDOM.nextInt(wordList.length)];
    }

    public String getWord() {
        var categoriesList = Category.values();
        return getWord(categoriesList[RANDOM.nextInt(categoriesList.length)]);
    }
}
