package fr.santa.magic.character.humanoid;

import fr.santa.magic.character.Sex;
import fr.santa.magic.config.GameConfig;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class SpriteStateTest {

    private Sprite newSprite() {
        return new Sprite("Tom", Sex.MALE, 32);
    }

    /**
     * At the instantiation of the sprite it is not prankster.
     */
    @Test
    public void newSpriteIsNotPrankster() {
        Sprite sprite = newSprite();
        assertFalse(sprite.isPrankster());
    }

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

    @Test
    public void normalSpriteEventuallyBecomesPrankster() {
        Sprite sprite = newSprite();
        sprite.setState(new PranksterState(3));
        for (int i = 0; i<1000; ++i) {
            if (sprite.isPrankster()) {
                break;
            }
            sprite.nextTurn(new Random(42));
        }
        assertTrue(sprite.isPrankster());

        for (int i = 0; i <= GameConfig.PRANK_DURATION_TURNS; ++i) {
            sprite.nextTurn(new Random(42));
        }
        assertFalse(sprite.isPrankster());
    }
    @Test
    public void sameSeedGivesSameSequence() {
        Sprite sprite1 = newSprite();
        Sprite sprite2 = newSprite();

        for (int i = 0; i < 50 ; i++) {
            sprite1.nextTurn(new Random(33));
            sprite2.nextTurn(new Random(33));
            assertEquals(sprite1.isPrankster(), sprite2.isPrankster());
        }
    }

    @Test
    public void setStateRefusesNull() {
        Sprite sprite = newSprite();
        assertThrows(IllegalArgumentException.class, ()->{
            sprite.setState(null);
        });
    }

    @Test
    public void pranksterStateRefusesNonPositiveTurns() {

    }

}
