package fr.santa.magic.village;

import fr.santa.magic.building.*;
import fr.santa.magic.character.Sex;
import fr.santa.magic.character.creature.Reindeer;
import fr.santa.magic.character.creature.Snowman;
import fr.santa.magic.character.humanoid.Elf;
import fr.santa.magic.character.humanoid.Prank;
import fr.santa.magic.character.humanoid.PranksterState;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.character.werewolf.Colony;
import fr.santa.magic.character.werewolf.Werewolf;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.exception.BuildingFullException;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the placement, moves and deaths of characters in the village.
 */
public class VillageTest {

    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    private Village newVillage() {
        GameClock clock = new GameClock();
        ClockTower tower = new ClockTower(20, 5, clock);
        Colony colony = new Colony(new Random(42));
        return new Village(1000, 1000, colony, clock, tower);
    }

    @Test
    public void failedArrivalLeavesCharacterInStartingBuilding() throws Exception {
        Village village = newVillage();
        Building from = new Building(50, 10) {
        };
        Building to = new Building(50, 1) {
        };
        village.addBuilding(from);
        village.addBuilding(to);
        to.welcome(newSprite());

        Sprite sprite = newSprite();
        village.register(sprite, from);

        assertThrows(BuildingFullException.class, () -> village.move(sprite, from, to));
        assertEquals(from, village.findBuildingOf(sprite));
    }

    @Test
    public void twoDeathsInTheSameBuildingRaiseNoException() throws Exception {
        Village village = newVillage();
        Building building = new Building(50, 10) {
        };
        village.addBuilding(building);

        Sprite first = newSprite();
        Sprite second = newSprite();
        village.register(first, building);
        village.register(second, building);

        village.markDead(first);
        village.markDead(second);

        assertDoesNotThrow(village::removeDeadCharacters);
        assertEquals(0, building.getOccupantCount());
    }

    /**
     * Checks that a humanoid is sent to a dormitory of its sex.
     */
    @Test
    public void humanoidIsSentToDormitory() throws Exception {
        Village village = newVillage();
        Workshop workshop = new Workshop(50, 10);
        Dormitory dormitory = new Dormitory(50, 10, Sex.MALE);

        village.addBuilding(workshop);
        village.addBuilding(dormitory);

        Sprite sprite = newSprite();
        village.register(sprite, workshop);

        assertTrue(village.sendToRest(sprite));
        assertSame(dormitory, village.findBuildingOf(sprite));
    }

    /**
     * Checks that a creature is sent to an enclosure.
     */
    @Test
    public void creatureIsSentToEnclosure() throws Exception {
        Village village = newVillage();
        Building building = new Building(50, 10) {
        };
        Enclosure enclosure = new Enclosure(50, 10);

        village.addBuilding(enclosure);
        village.addBuilding(building);

        Reindeer reindeer = new Reindeer("Rudolph", Sex.MALE, 5);
        village.register(reindeer, building);

        assertTrue(village.sendToRest(reindeer));
        assertSame(enclosure, village.findBuildingOf(reindeer));
    }

    /**
     * Checks that a character stays where it is when no rest building has room.
     */
    @Test
    public void characterStaysWhenNoRestBuildingHasRoom() throws Exception {
        Village village = newVillage();
        Workshop workshop = new Workshop(50, 10);
        Dormitory dormitory = new Dormitory(50, 1, Sex.MALE);

        village.addBuilding(workshop);
        village.addBuilding(dormitory);

        Sprite sprite = newSprite();
        dormitory.welcome(newSprite());

        village.register(sprite, workshop);

        assertFalse(village.sendToRest(sprite));
        assertSame(workshop, village.findBuildingOf(sprite));
    }

    /**
     * Checks that a tired character goes to rest in a dormitory at the end of its turn.
     */
    @Test
    public void tiredCharacterRestsInDormitoryAtEndOfTurn() throws Exception {
        Village village = newVillage();
        Workshop workshop = new Workshop(50, 10);
        Dormitory dormitory = new Dormitory(50, 10, Sex.MALE);

        village.addBuilding(workshop);
        village.addBuilding(dormitory);

        Sprite sprite = newSprite();

        village.register(sprite, workshop);

        sprite.increaseOrDecreaseFatigue(GameConfig.REST_THRESHOLD + 5);
        village.endOfTurn(sprite);

        assertFalse(sprite.isActive());
        assertSame(dormitory, village.findBuildingOf(sprite));
    }

    /**
     * Checks that a resting character keeps its fatigue when no dormitory has room.
     */
    @Test
    public void restingCharacterKeepsFatigueWhenNoRoom() throws Exception {
        Village village = newVillage();
        Workshop workshop = new Workshop(50, 10);
        Dormitory dormitory = new Dormitory(50, 1, Sex.MALE);

        village.addBuilding(workshop);
        village.addBuilding(dormitory);

        dormitory.welcome(newSprite());

        Sprite sprite = newSprite();

        village.register(sprite, workshop);

        sprite.rest();
        sprite.increaseOrDecreaseFatigue(GameConfig.WAKE_THRESHOLD - 5);

        int fatigueBefore = sprite.getFatigue();

        village.endOfTurn(sprite);

        assertSame(workshop, village.findBuildingOf(sprite));
        assertEquals(fatigueBefore, sprite.getFatigue());
        assertFalse(sprite.isActive());
    }

    /**
     * Checks that a worker in a workshop is not affected by a prank.
     */
    @Test
    public void workerAtWorkIsNotAffectedByPrank() throws Exception {
        Village village = newVillage();
        Workshop workshop = new Workshop(50, 10);
        village.addBuilding(workshop);

        Sprite prankster = newSprite();
        prankster.setState(new PranksterState(GameConfig.PRANK_DURATION_TURNS));
        Elf elf = new Elf("Buddy", Sex.MALE, 30);
        village.register(prankster, workshop);
        village.register(elf, workshop);

        int magicBefore = elf.getChristmasMagic();
        village.playPrank(Prank.MAGIC_MILK, prankster);

        assertEquals(magicBefore, elf.getChristmasMagic());
    }

    /**
     * Checks that a worker outside a workplace gains magic from a prank.
     */
    @Test
    public void workerOutsideWorkplaceGainsMagicFromPrank() throws Exception {
        Village village = newVillage();
        Dormitory dormitory = new Dormitory(50, 10, Sex.MALE);
        village.addBuilding(dormitory);

        Sprite prankster = newSprite();
        prankster.setState(new PranksterState(GameConfig.PRANK_DURATION_TURNS));
        Elf elf = new Elf("Buddy", Sex.MALE, 30);
        village.register(prankster, dormitory);
        village.register(elf, dormitory);

        int magicBefore = elf.getChristmasMagic();
        village.playPrank(Prank.MAGIC_MILK, prankster);

        assertEquals(magicBefore + GameConfig.PRANK_MAGIC_EFFECT, elf.getChristmasMagic());
    }

    /**
     * Checks that a melted snowman is removed from the village.
     */
    @Test
    public void meltedSnowmanIsRemovedFromVillage() throws Exception {
        Village village = newVillage();
        Building building = new Building(50, 10) {
        };
        village.addBuilding(building);

        Snowman snowman = new Snowman("olaf", Sex.MALE, 15);
        village.register(snowman, building);

        for (int i = 0; i < GameConfig.SNOWMAN_MAX_TURNS_INDOORS; i++) {
            village.endOfTurn(snowman);
        }
        village.removeDeadCharacters();
        assertNull(village.findBuildingOf(snowman));
    }

    @Test
    void restingHumanoidIsDevouredAndWitnessLosesMagic() throws Exception {
        Village village = newVillage();

        Building building = new Building(50, 10, false) {
        };
        village.addBuilding(building);

        Sprite victim = new Sprite("Victim", Sex.MALE, 20);
        Sprite witness = new Sprite("Witness", Sex.MALE, 20);
        Werewolf wolf = new Werewolf("Alan", Sex.MALE, 30);

        village.register(victim, building);
        village.register(witness, building);
        village.register(wolf, building);

        victim.rest();
        witness.makeSound();
        int magicBefore = witness.getChristmasMagic();

        village.checkDeadlyEncounters(new Random(42));
        village.removeDeadCharacters();

        assertNull(village.findBuildingOf(victim));
        assertSame(building, village.findBuildingOf(witness));
        assertEquals(
                Math.max(GameConfig.MIN_STAT, magicBefore - GameConfig.WITNESS_MAGIC_LOSS),
                witness.getChristmasMagic());
        assertFalse(witness.hasMadeSoundThisTurn());
    }
}