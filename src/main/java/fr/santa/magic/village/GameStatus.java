package fr.santa.magic.village;

/**
 * State of a game: still running, won or lost.
 */
public enum GameStatus {
    /** The game goes on. */
    RUNNING,
    /** The game is won. */
    WON,
    /** The game is lost. */
    LOST
}