package fr.santa.magic.village;

import fr.santa.magic.config.GameConfig;

/**
 * Decides whether the game is won or lost from the village's total magic.
 */
public class GameOutcome {

    private final int startMagic;

    /**
     * Creates the referee of a game.
     *
     * @param startMagic the total magic of the village when the game starts
     */
    public GameOutcome(int startMagic) {
        this.startMagic = startMagic;
    }

    /**
     * Same as evaluate(int), but the game is lost when Christmas comes before the victory.
     *
     * @param currentMagic the total magic of the village now
     * @param turn         the current turn
     * @return WON, LOST or RUNNING
     */
    public GameStatus evaluate(int currentMagic, int turn) {
        GameStatus status = evaluate(currentMagic);
        if (status == GameStatus.RUNNING && turn >= GameConfig.CHRISTMAS_TURN) {
            return GameStatus.LOST;
        }
        return status;
    }

    /**
     * Compares the current magic with the starting magic.
     *
     * @param currentMagic the total magic of the village now
     * @return WON above the win threshold, LOST below the lose threshold, RUNNING otherwise
     */
    public GameStatus evaluate(int currentMagic) {
        if (currentMagic * 100 >= startMagic * GameConfig.WIN_PERCENT) {
            return GameStatus.WON;
        }
        if (currentMagic * 100 <= startMagic * GameConfig.LOSE_PERCENT) {
            return GameStatus.LOST;
        }
        return GameStatus.RUNNING;
    }

    /**
     * Returns the magic needed to win.
     *
     * @return the win threshold
     */
    public int getWinThreshold() {
        return startMagic * GameConfig.WIN_PERCENT / 100;
    }

    /**
     * Returns the magic under which the game is lost.
     *
     * @return the lose threshold
     */
    public int getLoseThreshold() {
        return startMagic * GameConfig.LOSE_PERCENT / 100;
    }

    /**
     * Returns the message shown to the player for a status.
     *
     * @param status the status of the game
     * @return the message to display
     */
    public String message(GameStatus status) {
        return switch (status) {
            case WON -> "Victoire ! La magie de Noël déborde : la tournée du Père Noël peut partir !";
            case LOST -> "Défaite... La magie de Noël s'est éteinte, la tournée est annulée.";
            case RUNNING -> "La partie continue.";
        };
    }
}