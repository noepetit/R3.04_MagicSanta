package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.humanoid.Fairy;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.exception.AccessDeniedException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests the single-sex rule of the dormitory.
 */
public class DormitoryTest {

    @Test
    public void womenDormitoryAcceptsFemale() throws Exception {
        Dormitory d = new Dormitory(50, 10, Sex.FEMALE);
        d.welcome(new Fairy("Clochette", Sex.FEMALE, 20));
        assertEquals(1, d.getOccupantCount());
    }

    @Test
    public void womenDormitoryRefusesMale() {
        Dormitory d = new Dormitory(50, 10, Sex.FEMALE);
        Sprite sprite = new Sprite("Jerry", Sex.MALE, 20);
        assertThrows(AccessDeniedException.class, () -> d.welcome(sprite));
        assertEquals(0, d.getOccupantCount());
    }
}