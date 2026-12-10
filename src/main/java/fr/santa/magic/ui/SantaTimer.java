package fr.santa.magic.ui;

/**
 * Counts down Santa's turn in a separate thread.
 */
public class SantaTimer implements Runnable {

    private final int seconds;
    private boolean timeUp;

    /**
     * Creates a timer for Santa's turn.
     *
     * @param seconds the duration of the turn, in seconds
     */
    public SantaTimer(int seconds) {
        this.seconds = seconds;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(seconds * 1000L);
            setTimeUp();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Records that the time is up.
     */
    private synchronized void setTimeUp() {
        timeUp = true;
    }

    /**
     * Checks whether the time is up.
     *
     * @return true if the time is up, false otherwise
     */
    public synchronized boolean isTimeUp() {
        return timeUp;
    }
}