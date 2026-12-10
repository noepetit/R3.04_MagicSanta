package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.creature.Reindeer;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.exception.AccessDeniedException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests the post office.
 */
public class PostOfficeTest {

    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    private Reindeer newReindeer() {
        return new Reindeer("Rudolph", Sex.MALE, 5);
    }

    @Test
    public void postOfficeAcceptsHumanoid() throws Exception {
        PostOffice p = new PostOffice(50, 10);
        Sprite sprite = newSprite();
        p.welcome(sprite);
        assertEquals(1, p.getOccupantCount());
    }

    @Test
    public void postOfficeRefusesCreature() {
        PostOffice p = new PostOffice(50, 10);
        Reindeer r = newReindeer();
        assertThrows(AccessDeniedException.class, () -> p.welcome(r));
        assertEquals(0, p.getOccupantCount());
    }
}