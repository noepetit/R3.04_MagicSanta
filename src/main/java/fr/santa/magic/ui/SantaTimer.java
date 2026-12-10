package fr.santa.magic.ui;

/**
 * Counts down Santa's turn in a separate thread.
 */
public class SantaTimer implements Runnable {

    private final int seconds;
    private boolean timeUp;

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

    private synchronized void setTimeUp() {
        timeUp = true;
    }

    public synchronized boolean isTimeUp() {
        return timeUp;
    }
}