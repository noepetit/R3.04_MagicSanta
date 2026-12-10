package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.creature.Reindeer;
import fr.santa.magic.character.humanoid.Sprite;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests the confectionery.
 */
public class ConfectioneryTest {

    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    private Reindeer newReindeer() {
        return new Reindeer("Rudolph", Sex.MALE, 5);
    }

    @Test
    public void confectioneryAcceptsHumanoid() throws Exception {
        Confectionery c = new Confectionery(50, 10);
        c.welcome(newSprite());
        assertEquals(1, c.getOccupantCount());
    }

    @Test
    public void confectioneryAcceptsCreature() throws Exception {
        Confectionery c = new Confectionery(50, 10);
        c.welcome(newReindeer());
        assertEquals(1, c.getOccupantCount());
    }
}