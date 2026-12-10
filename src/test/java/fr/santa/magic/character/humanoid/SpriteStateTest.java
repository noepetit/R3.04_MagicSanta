package fr.santa.magic.character.humanoid;

import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the switch between the normal and prankster states of a sprite.
 */
public class SpriteStateTest {

    private Sprite newSprite() {
        return new Sprite("Tom", Sex.MALE, 32);
    }

    /**
     * Tests the state pattern of {@link Sprite}: normal and prankster states.
     */
    @Test
    public void newSpriteIsNotPrankster() {
        Sprite sprite = newSprite();
        assertFalse(sprite.isPrankster());
    }

    /**
     * Checks that a new sprite is not a prankster.
     */
    @Test
    public void pranksterStateLastsConfiguredTurns() {
        Sprite sprite = newSprite();
        sprite.setState(new PranksterState(3));

        sprite.nextTurn(new Random(42));
        sprite.nextTurn(new Random(42));

        assertTrue(sprite.isPrankster());

        sprite.nextTurn(new Random(42));

        assertFalse(sprite.isPrankster());
    }

    /**
     * Checks that sprite becomes mischievous and then becomes normal again after PRANK_DURATION_TURNS.
     */
    @Test
    public void normalSpriteEventuallyBecomesPrankster() {
        Sprite sprite = newSprite();
        Random random = new Random(42);

        for (int i = 0; i < 1000; ++i) {
            if (sprite.isPrankster()) {
                break;
            }
            sprite.nextTurn(random);
        }
        assertTrue(sprite.isPrankster());

        for (int i = 0; i < GameConfig.PRANK_DURATION_TURNS; ++i) {
            sprite.nextTurn(random);
        }
        assertFalse(sprite.isPrankster());
    }

    /**
     * Checks that, with a fixed seed, a normal sprite eventually becomes a prankster and returns to normal after {@code PRANK_DURATION_TURNS} turns.
     */
    @Test
    public void sameSeedGivesSameSequence() {
        Sprite sprite1 = newSprite();
        Sprite sprite2 = newSprite();
        Random random1 = new Random(33);
        Random random2 = new Random(33);

        for (int i = 0; i < 50; i++) {
            sprite1.nextTurn(random1);
            sprite2.nextTurn(random2);
            assertEquals(sprite1.isPrankster(), sprite2.isPrankster());
        }
    }

    /**
     * Checks that two sprites driven by generators with the same seed go through the same sequence of states.
     */
    @Test
    public void setStateRefusesNull() {
        Sprite sprite = newSprite();
        assertThrows(IllegalArgumentException.class, () -> {
            sprite.setState(null);
        });
    }


    /**
     * Checks that a prankster state cannot be created with zero or negative turns.
     */
    @Test
    public void pranksterStateRefusesNonPositiveTurns() {
        assertThrows(IllegalArgumentException.class, () -> {
            new PranksterState(0);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new PranksterState(-1);
        });
    }

}
