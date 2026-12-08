package fr.santa.magic.character.werewolf;

import fr.santa.magic.character.Sex;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class PackTest {
    @Test
    void changesAlphaMaleAfterDomination() {
        Pack pack = new Pack();
        Werewolf alan = new Werewolf("Alan", Sex.MALE, 30, 80, 0.5);
        Werewolf leo = new Werewolf("Leo", Sex.MALE, 30, 60, 0.5);
        Werewolf lou = new Werewolf("Lou", Sex.FEMALE, 30, 70, 0.5);

        pack.add(List.of(alan, leo, lou));
        pack.createHierarchy();

        assertSame(alan, pack.getAlphaCouple().getMale());
        assertSame(lou, pack.getAlphaCouple().getFemale());

        alan.setRank(Rank.BETA);
        leo.setRank(Rank.ALPHA);
        pack.formAlphaCouple(leo);

        assertSame(leo, pack.getAlphaCouple().getMale());
        assertSame(lou, pack.getAlphaCouple().getFemale());
        assertTrue(pack.getAlphaCouple().isComplete());
    }

    @Test
    void retriesAnIncompleteCouple() {
        Pack pack = new Pack();
        Werewolf alan = new Werewolf("Alan", Sex.MALE, 30);
        Werewolf youngWolf = new Werewolf("Mila", Sex.FEMALE, 17);

        pack.add(List.of(alan, youngWolf));
        pack.createHierarchy();

        assertFalse(pack.getAlphaCouple().isComplete());
        assertNull(pack.getAlphaCouple().getFemale());

        Werewolf lou = new Werewolf("Lou", Sex.FEMALE, 30);
        pack.add(lou);
        pack.retryIncompleteAlphaCouple();

        assertSame(alan, pack.getAlphaCouple().getMale());
        assertSame(lou, pack.getAlphaCouple().getFemale());
        assertTrue(pack.getAlphaCouple().isComplete());
    }

    @Test
    void replacesAlphaImmediatelyWhenHeLeaves() {
        Pack pack = new Pack();
        Werewolf alan = new Werewolf("Alan", Sex.MALE, 30, 80, 0.5);
        Werewolf leo = new Werewolf("Leo", Sex.MALE, 30, 60, 0.5);
        Werewolf lou = new Werewolf("Lou", Sex.FEMALE, 30, 70, 0.5);

        pack.add(List.of(alan, leo, lou));
        pack.createHierarchy();
        alan.leavePack();

        assertTrue(alan.isLone());
        assertEquals(Rank.LONE, alan.getRank());
        assertFalse(pack.getMembers().contains(alan));
        assertSame(leo, pack.getAlphaCouple().getMale());
    }

    @Test
    void omegaLosesEvenWithAHigherLevel() {
        Pack pack = new Pack();
        Werewolf alan = new Werewolf("Alan", Sex.MALE, 30, 40, 0.5);
        Werewolf leo = new Werewolf("Leo", Sex.MALE, 30, 60, 0.5);
        pack.add(List.of(alan, leo));
        alan.setRank(Rank.BETA);
        leo.setRank(Rank.OMEGA);

        Colony colony = new Colony(new Random(42));
        colony.register(alan);
        colony.register(leo);
        List<Howl> howls = new ArrayList<>();
        colony.getHowls().subscribe(howls::add);

        assertTrue(alan.getLevel() < leo.getLevel());
        assertTrue(alan.tryToDominate(leo));

        assertEquals(Rank.OMEGA, alan.getRank());
        assertEquals(Rank.BETA, leo.getRank());
        assertEquals(1, alan.getDominationFactor());
        assertEquals(-1, leo.getDominationFactor());

        assertEquals(2, howls.size());
        assertEquals(DominationHowl.class, howls.get(0).getClass());
        assertSame(alan, howls.get(0).getEmitter());
        assertEquals(SubmissionHowl.class, howls.get(1).getClass());
        assertSame(leo, howls.get(1).getEmitter());
    }

    @Test
    void alphaFemaleCannotBeChallenged() {
        Pack pack = new Pack();
        Werewolf alan = new Werewolf("Alan", Sex.MALE, 30, 80, 0.5);
        Werewolf lou = new Werewolf("Lou", Sex.FEMALE, 30, 30, 0.5);
        pack.add(List.of(alan, lou));
        pack.createHierarchy();

        assertSame(lou, pack.getAlphaCouple().getFemale());
        assertFalse(alan.considersWeaker(lou));
        assertFalse(alan.tryToDominate(lou));
        assertEquals(0, alan.getDominationFactor());
        assertEquals(Rank.ALPHA, lou.getRank());
    }
}