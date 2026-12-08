package fr.santa.magic.character.humanoid;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.Character;
import fr.santa.magic.character.creature.Snowman;
import fr.santa.magic.config.GameConfig;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the pranks played by a sprite.
 */
public class SpritePrankTest {

    private Sprite newSprite() {
        return new Sprite("Messi", Sex.MALE, 32);
    }

    private Visitor newVisitor() {
        return new Visitor("Ronaldo", Sex.MALE, 9);
    }

    private Snowman newSnowman() {
        return new Snowman("Neymar", Sex.MALE, 9);
    }

    /** Returns a new sprite in the prankster state. */
    private Sprite newPrankster(){
        Sprite sprite = newSprite();
        sprite.setState(new PranksterState(GameConfig.PRANK_DURATION_TURNS));
        return sprite;
    }

    /** Checks that a prank has no effect when the sprite is not a prankster. */
    @Test
    public void prankDoesNothingWhenNotPrankster() {
        Sprite sprite = newSprite();
        Sprite spriteWitness = newSprite();
        Snowman snowman = newSnowman();
        Visitor visitor = newVisitor();
        int spriteWitnessBefore = spriteWitness.getChristmasMagic();
        int snowmanBefore = snowman.getChristmasMagic();
        int visitorBefore = visitor.getChristmasMagic();

        sprite.playPrank(Prank.MAGIC_MILK, List.of(spriteWitness, snowman, visitor), false);

        assertEquals(spriteWitnessBefore, spriteWitness.getChristmasMagic());
        assertEquals(snowmanBefore, snowman.getChristmasMagic());
        assertEquals(visitorBefore, visitor.getChristmasMagic());
    }

    /** Checks that a prank increases the magic of a humanoid witness. */
    @Test
    public void prankIncreasesHumanoidMagic() {
        Sprite sprite = newPrankster();
        Sprite witness = newSprite();
        int before = witness.getChristmasMagic();

        sprite.playPrank(Prank.SOCK_SOUP, List.of(witness), false);

        assertEquals(before + GameConfig.PRANK_MAGIC_EFFECT, witness.getChristmasMagic());
    }

    /** Checks that a prank decreases the magic of a creature witness. */
    @Test
    public void prankDecreasesCreatureMagic() {
        Sprite sprite = newPrankster();
        Snowman snowman = newSnowman();
        int before = snowman.getChristmasMagic();

        sprite.playPrank(Prank.TOILET_PAPER_ROLL, List.of(snowman), false);

        assertEquals(before - GameConfig.PRANK_MAGIC_EFFECT, snowman.getChristmasMagic());
    }

    /** Checks that a prank does not affect a worker in a workplace. */
    @Test
    public void prankDoesNotAffectWorkerAtWork() {
        Sprite sprite = newPrankster();
        Sprite witness = newSprite();
        int before = witness.getChristmasMagic();

        sprite.playPrank(Prank.GOOGLY_EYES, List.of(witness), true);

        assertEquals(before, witness.getChristmasMagic());
    }

    /** Checks that a prank affects a non-worker in a workplace, doubled for a visitor. */
    @Test
    public void prankAffectsNonWorkerAtWorkplace() {
        Sprite sprite = newPrankster();
        Visitor visitor = newVisitor();
        int before = visitor.getChristmasMagic();

        sprite.playPrank(Prank.ZIP_LINE, List.of(visitor), true);

        assertEquals(before + 2 * GameConfig.PRANK_MAGIC_EFFECT, visitor.getChristmasMagic());
    }

    /** Checks that the prankster is not affected and the witness list is not modified. */
    @Test
    public void prankIgnoresPranksterAmongWitnesses() {
        Sprite sprite = newPrankster();
        Snowman snowman = newSnowman();
        List<Character> witnesses = List.of(sprite, snowman);
        int spriteBefore = sprite.getChristmasMagic();
        int snowmanBefore = snowman.getChristmasMagic();

        sprite.playPrank(Prank.MAGIC_MILK, witnesses, false);

        assertEquals(spriteBefore, sprite.getChristmasMagic());
        assertEquals(snowmanBefore - GameConfig.PRANK_MAGIC_EFFECT, snowman.getChristmasMagic());
        assertEquals(2, witnesses.size());
    }

    /** Checks that null arguments are refused. */
    @Test
    public void playPrankRefusesNull() {
        Sprite sprite = newPrankster();
        List<Character> withNull = Arrays.asList(newSnowman(), null);

        assertThrows(IllegalArgumentException.class, () -> sprite.playPrank(null, List.of(), false));
        assertThrows(IllegalArgumentException.class, () -> sprite.playPrank(Prank.MAGIC_MILK, null, false));
        assertThrows(IllegalArgumentException.class, () -> sprite.playPrank(Prank.MAGIC_MILK, withNull, false));
    }
}
