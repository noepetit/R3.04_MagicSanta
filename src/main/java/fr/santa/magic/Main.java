package fr.santa.magic;

import fr.santa.magic.building.*;
import fr.santa.magic.character.Character;
import fr.santa.magic.character.CharacterFactory;
import fr.santa.magic.character.Sex;
import fr.santa.magic.character.werewolf.Colony;
import fr.santa.magic.character.werewolf.Werewolf;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.exception.VillageException;
import fr.santa.magic.food.FoodKind;
import fr.santa.magic.ui.Menu;
import fr.santa.magic.village.GameClock;
import fr.santa.magic.village.Santa;
import fr.santa.magic.village.Village;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Starts the game in the console.
 */
public class Main {
    /**
     * Builds the village and plays turns until the game is won or lost.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        Random random = new Random();
        GameClock clock = new GameClock();
        Colony colony = new Colony(random);
        ClockTower clockTower = new ClockTower(20, 5, clock);
        Village village = new Village(1000, 100, colony, clock, clockTower);
        Santa santa = new Santa();
        Menu menu = new Menu(new Scanner(System.in), santa, village);
        Simulation simulation = new Simulation(village, colony, clock, santa, menu, random);

        setUpStartingVillage(village, clockTower, random);

        while (simulation.playTurn()) {
            // the game goes on until it is won or lost
        }
    }

    /**
     * Adds the starting buildings, the first two werewolves and random characters to the village.
     *
     * @param village the village to fill
     * @param clockTower the clock tower of the village
     * @param random the shared random generator
     */
    static void setUpStartingVillage(Village village, ClockTower clockTower, Random random) {
        try {
            Storehouse storehouse = new Storehouse(15, 1);
            for (FoodKind kind : FoodKind.values()) {
                storehouse.store(kind, 5);
            }
            Confectionery confectionery = new Confectionery(50, 10, List.of(storehouse));
            Playground playground = new Playground(60, 10);
            List<Building> homes = List.of(playground, confectionery, new Workshop(40, 8), new MagicSchool(40, 8));

            village.addBuilding(new SantaHouse(20, 1));
            village.addBuilding(clockTower);
            village.addBuilding(storehouse);
            for (Building b : homes) {
                village.addBuilding(b);
            }
            village.addBuilding(new PostOffice(40, 8));
            village.addBuilding(new ToyShop(40, 8));
            village.addBuilding(new Dormitory(30, 5, Sex.MALE));
            village.addBuilding(new Dormitory(30, 5, Sex.FEMALE));
            Enclosure enclosure = new Enclosure(40, 5);
            village.addBuilding(enclosure);
            village.register(new Werewolf("Alan", Sex.MALE, 30), enclosure);
            village.register(new Werewolf("Lou", Sex.FEMALE, 30), enclosure);

            CharacterFactory factory = new CharacterFactory(random);
            for (int i = 0; i < GameConfig.START_CHARACTERS; i++) {
                placeSomewhere(village, factory.createRandom(), homes);
            }
        } catch (VillageException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Places a character in the first building that accepts it.
     *
     * @param village the village
     * @param c the character to place
     * @param homes the buildings to try, in order
     */
    private static void placeSomewhere(Village village, Character c, List<Building> homes) {
        for (Building b : homes) {
            try {
                village.register(c, b);
                return;
            } catch (VillageException e) {
                // building full or forbidden: try the next one
            }
        }
    }
}
