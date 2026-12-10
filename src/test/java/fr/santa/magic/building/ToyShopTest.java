package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.creature.Reindeer;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.exception.AccessDeniedException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests the toy shop.
 */
public class ToyShopTest {

    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    private Reindeer newReindeer() {
        return new Reindeer("Rudolph", Sex.MALE, 5);
    }

    @Test
    public void toyShopAcceptsHumanoid() throws Exception {
        ToyShop t = new ToyShop(50, 10);
        Sprite sprite = newSprite();
        t.welcome(sprite);
        assertEquals(1, t.getOccupantCount());
    }

    @Test
    public void toyShopRefusesCreature() {
        ToyShop t = new ToyShop(50, 10);
        Reindeer r = newReindeer();
        assertThrows(AccessDeniedException.class, () -> t.welcome(r));
        assertEquals(0, t.getOccupantCount());
    }
}