package fr.santa.magic.village;

import org.junit.jupiter.api.Test;
import village.GameClock;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GameClockTest {

    //Test Horloge
    @Test
    public void turnFourIsDayOneHourZero() {
        GameClock clock = new GameClock();
        for (int i = 0; i < 4; i++) {
            clock.nextTurn();
        }

        assertEquals(1, clock.getDays());
        assertEquals(0, clock.getHours());
    }
}