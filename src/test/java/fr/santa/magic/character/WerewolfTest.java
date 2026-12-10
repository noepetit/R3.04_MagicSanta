package fr.santa.magic.character;

import fr.santa.magic.character.werewolf.Werewolf;
import fr.santa.magic.character.werewolf.AgeCategory;
import fr.santa.magic.character.werewolf.Rank;
import fr.santa.magic.config.GameConfig;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the werewolf: level, domination and howls.
 */
public class WerewolfTest {

    // Werewolf age tests
    @Test
    public void werewolfBecomesAdultAt18() {
        Werewolf youngWolf = new Werewolf("Alan", Sex.MALE, 17);
        Werewolf adultWolf = new Werewolf("Alan", Sex.MALE, 18);

        assertEquals(AgeCategory.YOUNG, youngWolf.getAgeCategory());
        assertEquals(AgeCategory.ADULT, adultWolf.getAgeCategory());
    }

    @Test
    public void werewolfBecomesOldAt65() {
        Werewolf adultWolf = new Werewolf("Alan", Sex.MALE, 64);
        Werewolf oldWolf = new Werewolf("Alan", Sex.MALE, 65);

        assertEquals(AgeCategory.ADULT, adultWolf.getAgeCategory());
        assertEquals(AgeCategory.OLD, oldWolf.getAgeCategory());
    }

    @Test
    public void strongerWerewolfHasHigherLevel() {
        Werewolf weakerWolf = new Werewolf("Alan", Sex.MALE, 24, 30, 0.5);
        Werewolf strongerWolf = new Werewolf("Paul", Sex.MALE, 24, 60, 0.5);

        assertTrue(strongerWolf.getLevel() > weakerWolf.getLevel());
    }

    @Test
    public void newbornWerewolfStartsWithNewbornMagic() {
        Werewolf newborn = new Werewolf("Pup", Sex.MALE, Rank.GAMMA, 10);

        assertEquals(0, newborn.getAge());
        assertEquals(GameConfig.NEWBORN_MAGIC, newborn.getChristmasMagic());
    }
}