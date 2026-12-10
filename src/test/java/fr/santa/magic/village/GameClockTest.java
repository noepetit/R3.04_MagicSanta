package fr.santa.magic.village;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the conversion of turns into hours, days and years.
 */
public class GameClockTest {

    private GameClock clockAfter(int turns) {
        GameClock clock = new GameClock();
        for (int i = 0; i < turns; i++) {
            clock.nextTurn();
        }
        return clock;
    }

    @Test
    public void oneYearIsOneDayOfFourTurns() {
        assertEquals(0, clockAfter(3).getYear());

        GameClock afterOneYear = clockAfter(4);
        assertEquals(1, afterOneYear.getYear());
        assertEquals(0, afterOneYear.getHours());

        assertEquals(2, clockAfter(8).getYear());
    }

    @Test
    public void newYearStartsEveryFourTurns() {
        assertFalse(clockAfter(0).isNewYear());
        assertFalse(clockAfter(3).isNewYear());
        assertTrue(clockAfter(4).isNewYear());
        assertFalse(clockAfter(5).isNewYear());
    }

    @Test
    public void nightIsFromSixPmToSixAm() {
        assertTrue(clockAfter(0).isNight());
        assertFalse(clockAfter(1).isNight());
        assertFalse(clockAfter(2).isNight());
        assertTrue(clockAfter(3).isNight());
    }

    @Test
    public void matingSeasonIsTrueOnlyForTheFirstTurnOfEachYear() {
        assertTrue(clockAfter(0).isMatingSeason());
        assertFalse(clockAfter(1).isMatingSeason());
        assertFalse(clockAfter(3).isMatingSeason());
        assertTrue(clockAfter(4).isMatingSeason());
    }
}