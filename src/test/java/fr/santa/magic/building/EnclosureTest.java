package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.creature.Reindeer;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.character.werewolf.Pack;
import fr.santa.magic.character.werewolf.Werewolf;
import fr.santa.magic.exception.AccessDeniedException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the entry rules of the enclosure.
 */
public class EnclosureTest {

    private Reindeer newReindeer() {
        return new Reindeer("Rudolph", Sex.MALE, 5);
    }

    private Werewolf newWerewolf() {
        return new Werewolf("Mechant", Sex.MALE, 30);
    }

    @Test
    public void enclosureIsClosedByDefault() {
        assertTrue(new Enclosure(50, 10).isClosed());
    }

    @Test
    public void enclosureCanBeOpen() {
        assertFalse(new Enclosure(50, 10, false).isClosed());
    }

    @Test
    public void enclosureRefusesHumanoid() {
        Enclosure e = new Enclosure(50, 10);
        Sprite sprite = new Sprite("Jerry", Sex.MALE, 20);
        assertThrows(AccessDeniedException.class, () -> e.welcome(sprite));
    }

    @Test
    public void enclosureWithReindeerRefusesWerewolf() throws Exception {
        Enclosure e = new Enclosure(50, 10);
        e.welcome(newReindeer());
        Werewolf wolf = newWerewolf();
        assertThrows(AccessDeniedException.class, () -> e.welcome(wolf));
        assertEquals(1, e.getOccupantCount());
    }

    @Test
    public void emptiedEnclosureAcceptsAnotherSpecies() throws Exception {
        Enclosure e = new Enclosure(50, 10);
        Reindeer reindeer = newReindeer();
        e.welcome(reindeer);
        e.release(reindeer);
        e.welcome(newWerewolf());
        assertEquals(1, e.getOccupantCount());
    }

    @Test
    public void enclosureRefusesWerewolfFromAnotherPack() throws Exception {
        Pack ownPack = new Pack();
        Werewolf alan = newWerewolf();
        ownPack.add(alan);
        Pack otherPack = new Pack();
        Werewolf leo = new Werewolf("Leo", Sex.MALE, 30);
        otherPack.add(leo);
        Enclosure e = new Enclosure(50, 10);
        e.setPack(ownPack);
        e.welcome(alan);
        assertThrows(AccessDeniedException.class, () -> e.welcome(leo));
        assertEquals(1, e.getOccupantCount());
    }
}
