package fr.santa.magic.character.werewolf;

import fr.santa.magic.building.Enclosure;
import fr.santa.magic.character.Sex;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class ColonyTest {

    @Test
    void twoLoneWerewolvesFormAPackOnTurnTwo() throws Exception {
        Colony colony = new Colony(new Random(42));
        Enclosure enclosure = new Enclosure(50, 10);
        Werewolf alan = new Werewolf("Alan", Sex.MALE, 30);
        Werewolf lou = new Werewolf("Lou", Sex.FEMALE, 30);

        enclosure.welcome(alan);
        enclosure.welcome(lou);
        colony.register(alan);
        colony.register(lou);

        colony.updatePacks(List.of(enclosure), 1);
        assertNull(enclosure.getPack());

        colony.updatePacks(List.of(enclosure), 2);
        Pack pack = enclosure.getPack();
        assertNotNull(pack);
        assertEquals(2, pack.getMembers().size());
        assertTrue(colony.getLoneWerewolves().isEmpty());

        alan.leavePack();
        assertSame(pack, enclosure.getPack());

        lou.leavePack();
        assertNull(enclosure.getPack());
        assertTrue(colony.getPacks().isEmpty());
    }

    @Test
    void releasedOmegaBecomesLone() throws Exception {
        Colony colony = new Colony(new Random(42));
        Enclosure enclosure = new Enclosure(50, 10);
        Werewolf alan = new Werewolf("Alan", Sex.MALE, 30);
        Werewolf lou = new Werewolf("Lou", Sex.FEMALE, 30);
        Werewolf leo = new Werewolf("Leo", Sex.MALE, 30);

        enclosure.welcome(alan);
        enclosure.welcome(lou);
        enclosure.welcome(leo);
        colony.register(alan);
        colony.register(lou);
        colony.register(leo);
        colony.createPacksIfPossible(List.of(enclosure));

        Pack pack = enclosure.getPack();
        assertNotNull(pack);
        pack.add(leo);
        leo.setRank(Rank.OMEGA);

        colony.releaseOmegas();

        assertFalse(pack.getMembers().contains(leo));
        assertEquals(List.of(leo), colony.getLoneWerewolves());
        assertTrue(enclosure.getOccupants().contains(leo));
    }
}