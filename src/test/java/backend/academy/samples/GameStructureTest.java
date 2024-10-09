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
        for (char testLetter = 'a'; testLetter < 'я'; ++testLetter) {
            assertFalse(gameStructure.checkLetter(testLetter)
                && testLetter != 'т' && testLetter != 'е' && testLetter != 'с'
                && testLetter != 'и' && testLetter != 'р' && testLetter != 'о'
                && testLetter != 'в' && testLetter != 'а' && testLetter != 'н');
        }
    }

    @Test
    void isAbleToPlayTest () {
        assertTrue(gameStructure.isAbleToPlay());
        gameStructure.checkLetter('т');
        gameStructure.checkLetter('и');
        for (int i = 0; i < 9; ++i){
            gameStructure.checkLetter('й');
            assertTrue(gameStructure.isAbleToPlay());
        }
        gameStructure.checkLetter('й');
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
        for (int i = 0; i < 10; ++i) {
            assertTrue(gameStructure.isGameRunning());
            gameStructure.checkLetter('й');
        }
        assertFalse(gameStructure.isGameRunning());
    }
}
