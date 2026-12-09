package fr.santa.magic.village;

import fr.santa.magic.building.Building;
import fr.santa.magic.building.ClockTower;
import fr.santa.magic.character.Sex;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.character.werewolf.Colony;
import fr.santa.magic.exception.BuildingFullException;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
        Building from = new Building(50, 10) {};
        Building to = new Building(50, 1) {};
        village.addBuilding(from);
        village.addBuilding(to);
        to.welcome(newSprite());

        Sprite sprite = newSprite();
        village.register(sprite, from);

        assertThrows(BuildingFullException.class, () -> village.move(sprite, from, to));
        assertEquals(from, village.findBuildingOf(sprite));
    }
}