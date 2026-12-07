package fr.santa.magic.character.humanoid;

import java.util.Random;

/**
 * Represents the state of a Sprite in the State model (normalState or prankState)
 */
public interface SpriteState {

    /**
     * Indicates whether the sprite is currently playing pranks.
     * @return true for prankster and false for otherwise
     */
    boolean isPrankster();

    /**
     * Advances the state by one turn and may replace it with another.
     * @param sprite the sprite that owns this state
     * @param random the shared random generator used to draw probabilities
     */
    void nextTurn(Sprite sprite, Random random);
}
