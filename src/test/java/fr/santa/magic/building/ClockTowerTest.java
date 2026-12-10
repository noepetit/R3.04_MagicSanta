package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.exception.AccessDeniedException;
import fr.santa.magic.village.GameClock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests that the clock tower tracks the total magic.
 */
public class ClockTowerTest {

    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    private ClockTower newClockTower() {
        return new ClockTower(50, 10, new GameClock());
    }

    @Test
    public void clockTowerRefusesEveryone() {
        ClockTower c = newClockTower();
        Sprite sprite = newSprite();
        assertThrows(AccessDeniedException.class, () -> c.welcome(sprite));
        assertEquals(0, c.getOccupantCount());
    }

    @Test
    public void threeTrackedCharactersSumTheirMagic() {
        ClockTower tower = newClockTower();
        Sprite a = newSprite();
        Sprite b = newSprite();
        Sprite c = newSprite();

        tower.track(a);
        tower.track(b);
        tower.track(c);

        assertEquals(a.getChristmasMagic() + b.getChristmasMagic() + c.getChristmasMagic(), tower.getTotalMagic());
    }

    @Test
    public void totalFollowsMagicGainsAndLosses() {
        ClockTower tower = newClockTower();
        Sprite sprite = newSprite();
        tower.track(sprite);
        int before = tower.getTotalMagic();

        sprite.increaseChristmasMagic(5);

        assertEquals(before + 5, tower.getTotalMagic());
    }

    @Test
    public void untrackRemovesCharacterMagicFromTotal() {
        ClockTower tower = newClockTower();
        Sprite sprite = newSprite();
        tower.track(sprite);

        tower.untrack(sprite);

        assertEquals(0, tower.getTotalMagic());
    }
}
