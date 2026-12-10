package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.creature.Reindeer;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.exception.AccessDeniedException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the workshop.
 */
public class WorkshopTest {

    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    private Reindeer newReindeer() {
        return new Reindeer("Rudolph", Sex.MALE, 5);
    }

    @Test
    public void workshopAcceptsHumanoid() throws Exception {
        Workshop w = new Workshop(50, 10);
        Sprite sprite = newSprite();
        w.welcome(sprite);
        assertEquals(1, w.getOccupantCount());
    }

    @Test
    public void workshopRefusesCreature() {
        Workshop w = new Workshop(50, 10);
        Reindeer r = newReindeer();
        assertThrows(AccessDeniedException.class, () -> w.welcome(r));
        assertEquals(0, w.getOccupantCount());
    }
}