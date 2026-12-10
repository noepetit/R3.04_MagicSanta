package fr.santa.magic.village;

import fr.santa.magic.config.GameConfig;

public class GameClock {

    private int turn;

    public void nextTurn(){
        turn++;
    }

    public int getTurn() {
        return turn;
    }

    public int getHours(){
        return (turn * GameConfig.HOURS_PER_TURN) % GameConfig.HOURS_PER_DAY;
    }

    public int getDays(){
        return (turn * GameConfig.HOURS_PER_TURN) / GameConfig.HOURS_PER_DAY;
    }

    public int getYear() {
        return getDays();
    }

    public int getDayInAYear(){
        return getDays() % GameConfig.DAYS_PER_YEAR;
    }

    public boolean isNight() {
        int hour = getHours();
        return hour >= GameConfig.NIGHT_START_HOUR || hour < GameConfig.NIGHT_END_HOUR;
    }

    public boolean isMatingSeason() {
        return getHours() < GameConfig.MATING_HOURS;
    }

    public boolean isNewYear() {
        return turn > 0 && getHours() == 0;
    }

    @Override
    public String toString() {
        return "Jour " + getDays() + ", " + getHours() + " h";
    }
}
