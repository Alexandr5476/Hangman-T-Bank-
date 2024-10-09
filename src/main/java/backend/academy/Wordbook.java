package backend.academy;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public final class Wordbook{
    private final Map<Category, String[]> words;

    public Wordbook(boolean complexity) {
        words = new HashMap<>();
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

    public String getWord (Category category) {
        Random randomizer = new Random();
        String[] wordList = words.get(category);
        return wordList[randomizer.nextInt(wordList.length)];
    }
    public String getWord() {
        Random randomizer = new Random();
        var categoriesList = Category.values();
        return getWord(categoriesList[randomizer.nextInt(categoriesList.length)]);
    }
}
