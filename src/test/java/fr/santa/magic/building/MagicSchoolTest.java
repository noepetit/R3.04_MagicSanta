package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.creature.Reindeer;
import fr.santa.magic.character.humanoid.Sprite;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests the magic school.
 */
public class MagicSchoolTest {

    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    private Reindeer newReindeer() {
        return new Reindeer("Rudolph", Sex.MALE, 5);
    }

    @Test
    public void magicSchoolAcceptsHumanoid() throws Exception {
        MagicSchool m = new MagicSchool(50, 10);
        m.welcome(newSprite());
        assertEquals(1, m.getOccupantCount());
    }

    @Test
    public void magicSchoolAcceptsCreature() throws Exception {
        MagicSchool m = new MagicSchool(50, 10);
        m.welcome(newReindeer());
        assertEquals(1, m.getOccupantCount());
    }
}