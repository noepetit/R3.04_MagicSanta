package fr.santa.magic.character.humanoid;

import java.util.Random;

/**
 * State of a sprite that is currently playing pranks, for a limited number of turns.
 */
public class PranksterState implements SpriteState{
    private int turnsLeft;

    public PranksterState(int turnsLeft) {
        this.turnsLeft = turnsLeft;
    }

    /**
     * Indicates whether the sprite is currently playing pranks.
     * @return true, because this state means the sprite is playing pranks
     */
    @Override
    public boolean isPrankster() {
        return true;
    }

    /**
     * Decreases the number of turns left and gives the sprite back its normal state when none are left. Unused: this state does not use the random generator.
     * @param sprite the sprite that owns this state
     * @param random the shared random generator used to draw probabilities
     */
    @Override
    public void nextTurn(Sprite sprite, Random random) {
        this.turnsLeft -= 1;
        if (turnsLeft <= 0) {
            sprite.setState(new NormalState());
        }
    }
}
