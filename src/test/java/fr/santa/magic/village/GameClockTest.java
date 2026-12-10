package fr.santa.magic.village;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameClockTest {

    @Test
    public void turnFourIsYearOne() {
        GameClock clock = new GameClock();
        for (int i = 0; i < 4; i++) {
            clock.nextTurn();
        }

        assertEquals(0, clock.getYear());
    }

    @Test
    public void matingSeasonIsTrueOnlyForTheFirstTurnOfEachDay() {
        GameClock clock = new GameClock();

        assertTrue(clock.isMatingSeason());

        clock.nextTurn();

        assertFalse(clock.isMatingSeason());
    }
}