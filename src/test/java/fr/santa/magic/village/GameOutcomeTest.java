package fr.santa.magic.village;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the victory and defeat conditions.
 */
public class GameOutcomeTest {

    private final GameOutcome outcome = new GameOutcome(100);

    @Test
    public void gameIsWonAtOneHundredTwentyPercent() {
        assertEquals(GameStatus.WON, outcome.evaluate(120));
        assertEquals(GameStatus.RUNNING, outcome.evaluate(119));
    }

    @Test
    public void gameIsLostAtFortyPercent() {
        assertEquals(GameStatus.LOST, outcome.evaluate(40));
        assertEquals(GameStatus.RUNNING, outcome.evaluate(41));
    }

    @Test
    public void startingMagicKeepsTheGameRunning() {
        assertEquals(GameStatus.RUNNING, outcome.evaluate(100));
    }

    @Test
    public void thresholdsFollowTheConfig() {
        assertEquals(120, outcome.getWinThreshold());
        assertEquals(40, outcome.getLoseThreshold());
    }

    @Test
    public void eachStatusHasAMessage() {
        assertTrue(outcome.message(GameStatus.WON).startsWith("Victoire"));
        assertTrue(outcome.message(GameStatus.LOST).startsWith("Défaite"));
    }
}