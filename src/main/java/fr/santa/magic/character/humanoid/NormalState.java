package fr.santa.magic.character.humanoid;

import fr.santa.magic.config.GameConfig;

import java.util.Random;

/**
 * Normal state of a Sprite, which the sprite becomes a prankster
 */
public class NormalState implements SpriteState {

    /**
     * Indicates whether the sprite is currently playing pranks.
     * @return false, because this state means the sprite is behaving normally
     */
    @Override
    public boolean isPrankster() {
        return false;
    }

    /**
     * Draws a number between 0 and 99, and if it is lower than {@code PRANKSTER_CHANCE} it becomes prankster.
     * @param sprite the sprite that owns this state
     * @param random the shared random generator used to draw probabilities
     */
    @Override
    public void nextTurn(Sprite sprite, Random random) {
        int roll = random.nextInt(100);
        if (roll < GameConfig.PRANKSTER_CHANCE) {
            sprite.setState(new PranksterState(GameConfig.PRANK_DURATION_TURNS));
        }
    }
}
