package backend.academy.samples;

import backend.academy.Game;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GameTest {
    Game game;
    ByteArrayOutputStream forOut = new ByteArrayOutputStream();

    @Test
    void letterInputTrueTest1() {
        byte[] forIn = {'r'};
        PrintStream out = new PrintStream(forOut);
        InputStream in = new ByteArrayInputStream(forIn);
        game = new Game(out, in);

        assertEquals('r', game.letterInput());
    }

    @Test
    void letterInputTrueTest2() {
        byte[] forIn = {'T'};
        PrintStream out = new PrintStream(forOut);
        InputStream in = new ByteArrayInputStream(forIn);
        game = new Game(out, in);

        assertEquals('t', game.letterInput());
    }
}
