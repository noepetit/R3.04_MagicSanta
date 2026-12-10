package fr.santa.magic;

import fr.santa.magic.building.ClockTower;
import fr.santa.magic.building.Confectionery;
import fr.santa.magic.building.Workshop;
import fr.santa.magic.character.Character;
import fr.santa.magic.character.CharacterFactory;
import fr.santa.magic.character.werewolf.Colony;
import fr.santa.magic.ui.Menu;
import fr.santa.magic.village.GameClock;
import fr.santa.magic.village.Santa;
import fr.santa.magic.village.Village;

import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

/**
 * Tests that the simulation plays turns without error.
 */
public class SimulationTest {

    @Test
    public void tenTurnsRunWithoutException() throws Exception {
        Random random = new Random(42);
        GameClock clock = new GameClock();
        Colony colony = new Colony(random);
        ClockTower clockTower = new ClockTower(20, 5, clock);
        Village village = new Village(1000, 100, colony, clock, clockTower);
        Confectionery confectionery = new Confectionery(50, 10);
        village.addBuilding(confectionery);

        CharacterFactory factory = new CharacterFactory(random);
        for (int i = 0; i < 5; i++) {
            Character c = factory.createRandom();
            village.register(c, confectionery);
        }

        Scanner scanner = new Scanner("5\n".repeat(10));
        Santa santa = new Santa();
        Menu menu = new Menu(scanner, santa, village);
        Simulation simulation = new Simulation(village, colony, clock, santa, menu, random);

        assertDoesNotThrow(() -> {
            for (int i = 0; i < 10; i++) {
                simulation.playTurn();
            }
        });
    }
}