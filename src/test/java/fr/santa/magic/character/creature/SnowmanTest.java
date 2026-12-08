package fr.santa.magic.character.creature;

import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the indoor melting rule of {@link Snowman}.
 */
public class SnowmanTest {

    /**
     * Returns a new snowman for the tests.
     *
     * @return a snowman that has spent no turn indoors
     */
    private Snowman newSnowman() {
        return new Snowman("Didier", Sex.MALE, 8);
    }

    /**
     * Checks that the snowman melts after {@code SNOWMAN_MAX_TURNS_INDOORS} turns indoors.
     */
    @Test
    public void snowmanMeltsAfterMaxTurnsIndoors() {
        Snowman snowman = newSnowman();

        for (int i = 0; i < GameConfig.SNOWMAN_MAX_TURNS_INDOORS; ++i) {
            snowman.spendTurnIndoors();
        }

        assertTrue(snowman.isMelted());
    }

    /**
     * Checks that the snowman does not melt one turn before the limit.
     */
    @Test
    public void snowmanDoesNotMeltBeforeMaxTurns() {
        Snowman snowman = newSnowman();

        for (int i = 0; i < GameConfig.SNOWMAN_MAX_TURNS_INDOORS - 1; ++i) {
            snowman.spendTurnIndoors();
        }

        assertFalse(snowman.isMelted());
    }

    /**
     * Checks that a turn outdoors resets the indoor counter.
     */
    @Test
    public void turnOutdoorsResetsIndoorCounter() {
        Snowman snowman = newSnowman();
        snowman.spendTurnIndoors();
        snowman.spendTurnIndoors();

        snowman.spendTurnOutdoors();

        snowman.spendTurnIndoors();
        snowman.spendTurnIndoors();

        assertFalse(snowman.isMelted());
    }
}
