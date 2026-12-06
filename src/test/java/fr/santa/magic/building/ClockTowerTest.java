package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.exception.AccessDeniedException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ClockTowerTest {
    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    @Test
    public void clockTowerRefusesEveryone() {
        ClockTower c = new ClockTower(50, 10);
        Sprite sprite = newSprite();
        assertThrows(AccessDeniedException.class, () -> c.welcome(sprite));
        assertEquals(0, c.getOccupantCount());
    }
}
