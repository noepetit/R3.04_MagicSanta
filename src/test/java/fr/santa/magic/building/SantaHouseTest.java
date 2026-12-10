package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.exception.AccessDeniedException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests that Santa's house refuses every character.
 */
public class SantaHouseTest {
    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    @Test
    public void santaHouseRefusesEveryone() {
        SantaHouse s = new SantaHouse(50, 10);
        Sprite sprite = newSprite();
        assertThrows(AccessDeniedException.class, () -> s.welcome(sprite));
        assertEquals(0, s.getOccupantCount());
    }
}
