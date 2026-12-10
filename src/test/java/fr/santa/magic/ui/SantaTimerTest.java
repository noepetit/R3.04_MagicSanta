package fr.santa.magic.ui;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the countdown of Santa's turn.
 */
public class SantaTimerTest {

    @Test
    public void timerBecomesTrueAfterItsDuration() throws InterruptedException {
        SantaTimer timer = new SantaTimer(1);
        new Thread(timer).start();

        assertFalse(timer.isTimeUp());

        Thread.sleep(1500);

        assertTrue(timer.isTimeUp());
    }
}