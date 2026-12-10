package fr.santa.magic.character;

import fr.santa.magic.character.creature.Reindeer;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

/**
 * Tests the {@code CharacterFactory} class.
 */
public class CharacterFactoryTest {

    /**
     * Checks that two factories with the same seed create the same characters.
     */
    @Test
    public void sameSeedCreatesSameCharacters() {
        CharacterFactory first = new CharacterFactory(new Random(42));
        CharacterFactory second = new CharacterFactory(new Random(42));

        Character character1 = first.createRandom();
        Character character2 = second.createRandom();

        assertEquals(character1.getName(), character2.getName());
        assertEquals(character1.getSex(), character2.getSex());
        assertEquals(character1.getAge(), character2.getAge());
        assertEquals(character1.getClass(), character2.getClass());
    }

    /**
     * Checks that {@code create(REINDEER)} returns a {@code Reindeer}.
     */
    @Test
    public void createReindeerReturnsReindeer() {
        CharacterFactory factory = new CharacterFactory(new Random(42));
        Character character = factory.create(CharacterKind.REINDEER);

        assertInstanceOf(Reindeer.class, character);
    }
}
