package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.creature.Reindeer;
import fr.santa.magic.character.humanoid.Sprite;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Tests the playground.
 */
public class PlaygroundTest {

    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    private Reindeer newReindeer() {
        return new Reindeer("Rudolph", Sex.MALE, 5);
    }

    @Test
    public void playgroundIsOpen() {
        Playground p = new Playground(50, 10);
        assertFalse(p.isClosed());
    }

    @Test
    public void playgroundAcceptsHumanoid() throws Exception {
        Playground p = new Playground(50, 10);
        p.welcome(newSprite());
        assertEquals(1, p.getOccupantCount());
    }

    @Test
    public void playgroundAcceptsCreature() throws Exception {
        Playground p = new Playground(50, 10);
        p.welcome(newReindeer());
        assertEquals(1, p.getOccupantCount());
    }
}