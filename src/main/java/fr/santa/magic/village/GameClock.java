package fr.santa.magic.village;

import fr.santa.magic.config.GameConfig;

/**
 * Counts the turns and converts them into hours, days and years.
 */
public class GameClock {

    private int turn;

    /**
     * Moves on to the next turn.
     */
    public void nextTurn(){
        turn++;
    }

    /**
     * Returns the current turn.
     *
     * @return the turn number, starting at 0
     */
    public int getTurn() {
        return turn;
    }

    /**
     * Returns the hour of the day.
     *
     * @return the hour, from 0 to {@code HOURS_PER_DAY} - 1
     */
    public int getHours(){
        return (turn * GameConfig.HOURS_PER_TURN) % GameConfig.HOURS_PER_DAY;
    }

    /**
     * Returns the number of full days played.
     *
     * @return the number of days
     */
    public int getDays(){
        return (turn * GameConfig.HOURS_PER_TURN) / GameConfig.HOURS_PER_DAY;
    }

    /**
     * Returns the current year; one game day counts as one year.
     *
     * @return the year
     */
    public int getYear() {
        return getDays();
    }

    /**
     * Returns the day in the current year; always 1, since a year lasts one day.
     *
     * @return the day in the year
     */
    public int getDayInAYear(){
        return 1;
    }

    /**
     * Checks whether it is night.
     *
     * @return true between {@code NIGHT_START_HOUR} and {@code NIGHT_END_HOUR}, false otherwise
     */
    public boolean isNight() {
        int hour = getHours();
        return hour >= GameConfig.NIGHT_START_HOUR || hour < GameConfig.NIGHT_END_HOUR;
    }

    /**
     * Checks whether it is the werewolves' mating season.
     *
     * @return true during the first {@code MATING_HOURS} hours of the year, false otherwise
     */
    public boolean isMatingSeason() {
        return getHours() < GameConfig.MATING_HOURS;
    }

    /**
     * Checks whether a new year starts this turn.
     *
     * @return true at hour 0 after the first turn, false otherwise
     */
    public boolean isNewYear() {
        return turn > 0 && getHours() == 0;
    }

    @Override
    public String toString() {
        return "Jour " + getDays() + ", " + getHours() + " h";
    }
}
