package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.character.MagicChange;
import fr.santa.magic.util.Listener;
import fr.santa.magic.village.GameClock;

/**
 * Tracks the village's total Christmas magic and gives the time.
 */
public class ClockTower extends Building implements Listener<MagicChange> {

    private final GameClock clock;
    private int totalMagic;

    /**
     * Creates a clock tower that tracks no character yet.
     *
     * @param area building area
     * @param capacity maximum number of occupants
     * @param clock clock used to read the time
     */
    public ClockTower(int area, int capacity, GameClock clock) {
        super(area, capacity);
        this.clock = clock;
    }

    @Override
    protected boolean canWelcome(Character c) {
        return false;
    }

    /**
     * Subscribes the tower to the character and adds its current magic to the total.
     * @param c character to track
     */
    public void track(Character c) {
        c.getMagicEvents().subscribe(this);
        totalMagic += c.getChristmasMagic();
    }

    /**
     * Unsubscribes the tower and removes the character's current magic from the total.
     * @param c character to stop tracking
     */
    public void untrack(Character c) {
        c.getMagicEvents().unsubscribe(this);
        totalMagic -= c.getChristmasMagic();
    }

    /**
     * Updates the total whenever a tracked character's magic changes.
     * @param event magic change received
     */
    @Override
    public void onEvent(MagicChange event) {
        totalMagic += event.delta();
    }

    /**
     * Returns the total Christmas magic of the tracked characters.
     *
     * @return current total of Christmas magic across tracked characters
     */
    public int getTotalMagic() {
        return totalMagic;
    }

    /**
     * Returns the current time.
     *
     * @return current time, read from the clock
     */
    public String getTime() {
        return clock.toString();
    }
}