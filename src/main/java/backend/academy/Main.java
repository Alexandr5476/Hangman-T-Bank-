package backend.academy;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Main {
    public static void main(String[] args) {
        SelectingParameters selectingParameters = new SelectingParameters(System.out, System.in);
        Game game = new Game(System.out, System.in);
        game.start(selectingParameters.wordChoice(selectingParameters.complexityChoice()),
            selectingParameters.attemptsChoice());
    }
}
