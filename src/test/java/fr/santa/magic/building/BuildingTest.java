package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.character.Sex;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.exception.AccessDeniedException;
import fr.santa.magic.exception.BuildingFullException;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the common behavior of buildings: entry, exit and capacity.
 */
public class BuildingTest {

    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    @Test
    public void newBuildingIsEmptyAndClean() {
        Building b = new Building(50, 10){};
        assertEquals(Cleanliness.GOOD, b.getCleanliness());
        assertEquals(0, b.getOccupantCount());
    }

    @Test
    public void BuildingIsClosedByDefault() {
        Building b = new Building(50, 10){};
        assertTrue(b.isClosed());
    }

    @Test
    public void welcomeAddsCharacter() throws Exception{
        Building b = new Building(50, 10){};
        Sprite sprite = newSprite();
        b.welcome(sprite);
        assertEquals(1, b.getOccupantCount());
    }

    @Test
    public void releaseRemovesCharacter() throws Exception{
        Building b = new Building(50, 10){};
        Sprite sprite = newSprite();
        b.welcome(sprite);
        b.release(sprite);
        assertEquals(0, b.getOccupantCount());
    }

    @Test
    public void occupantsCannotBeModifiedFromOutside() {
        Building b = new Building(50, 10){};
        Sprite sprite = newSprite();
        assertThrows(UnsupportedOperationException.class, () -> b.getOccupants().add(sprite));
    }

    @Test
    public void refusedCharacterThrowsAccessDenied() {
        Building b = new Building(50, 10) {
            @Override
            protected boolean canWelcome(Character c) {
                return false;
            }
        };
        Sprite sprite = newSprite();
        assertThrows(AccessDeniedException.class, () -> b.welcome(sprite));
    }

    @Test
    public void fullBuildingRefusesCharacter() throws Exception {
        Building b = new Building(50, 2) {};
        b.welcome(newSprite());
        b.welcome(newSprite());

        assertThrows(BuildingFullException.class, () -> b.welcome(newSprite()));
        assertEquals(2, b.getOccupantCount());
    }

    /**
     * Checks that a workshop is a workplace.
     */
    @Test
    public void workshopIsWorkplace() {
        assertTrue(new Workshop(50, 10).isWorkplace());
    }

    /**
     * Checks that a dormitory is not a workplace.
     */
    @Test
    public void dormitoryIsNotWorkplace() {
        assertFalse(new Dormitory(50, 10, Sex.MALE).isWorkplace());
    }
}