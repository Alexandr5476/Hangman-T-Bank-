package backend.academy.samples;

import backend.academy.GameStructure;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Log4j2
public class GameStructureTest {

    GameStructure gameStructure;
    String word;

    @BeforeEach
    void setUp () {
        word = "тестирование";
        gameStructure = new GameStructure(word, 10);
    }

    @Test
    void checkLetterTrueTest () {
        for (char testLetter: word.toCharArray()) {
            assertTrue(gameStructure.checkLetter(testLetter));
        }
    }

    @Test
    void checkLetterFalseTest () {
        for (char l: "йцукгшщзхъ".toCharArray()) {
            assertFalse(gameStructure.checkLetter(l));
        }
    }

    @Test
    void isAbleToPlayTest () {
        assertTrue(gameStructure.isAbleToPlay());
        gameStructure.checkLetter('т');
        gameStructure.checkLetter('и');
        for (char l: "asdfghjkl".toCharArray()){
            gameStructure.checkLetter(l);
            assertTrue(gameStructure.isAbleToPlay());
        }
        gameStructure.checkLetter('m');
        assertFalse(gameStructure.isAbleToPlay());
    }

    @Test
    void isGameRunningTest1 () {
        String uniqueLetters = "тесирован";
        for (char testLetter: uniqueLetters.toCharArray()) {
            assertTrue(gameStructure.isGameRunning());
            gameStructure.checkLetter(testLetter);
        }
        assertFalse(gameStructure.isGameRunning());
    }

    @Test
    void isGameRunningTest2 () {
        for (char l: "asdfghjklm".toCharArray()) {
            assertTrue(gameStructure.isGameRunning());
            gameStructure.checkLetter(l);
        }
        assertFalse(gameStructure.isGameRunning());
    }
}
