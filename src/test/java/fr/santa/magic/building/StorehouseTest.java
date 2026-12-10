package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.exception.AccessDeniedException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests that the storehouse refuses every character.
 */
public class StorehouseTest {
    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    @Test
    public void storehouseRefusesEveryone() {
        Storehouse s = new Storehouse(50, 10);
        Sprite sprite = newSprite();
        assertThrows(AccessDeniedException.class, () -> s.welcome(sprite));
        assertEquals(0, s.getOccupantCount());
    }
}
