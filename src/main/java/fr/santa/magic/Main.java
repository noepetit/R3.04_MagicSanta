package fr.santa.magic;

import fr.santa.magic.building.*;
import fr.santa.magic.character.Character;
import fr.santa.magic.character.CharacterFactory;
import fr.santa.magic.character.Sex;
import fr.santa.magic.character.werewolf.Colony;
import fr.santa.magic.exception.VillageException;
import fr.santa.magic.ui.Menu;
import fr.santa.magic.village.GameClock;
import fr.santa.magic.village.Santa;
import fr.santa.magic.village.Village;

import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main() {
        Random random = new Random();
        GameClock clock = new GameClock();
        Colony colony = new Colony(random);
        ClockTower clockTower = new ClockTower(20, 5, clock);
        Village village = new Village(1000, 100, colony, clock, clockTower);
        Santa santa = new Santa();
        Menu menu = new Menu(new Scanner(System.in), santa, village);
        Simulation simulation = new Simulation(village, colony, clock, santa, menu, random);

        setUpStartingVillage(village, random);

        while (simulation.playTurn()) {
            // la partie continue jusqu'à victoire ou défaite
        }
    }

    private static void setUpStartingVillage(Village village, Random random) {
        try {
            Confectionery confectionery = new Confectionery(50, 10);
            village.addBuilding(new SantaHouse(20, 1));
            village.addBuilding(confectionery);
            village.addBuilding(new Dormitory(30, 5, Sex.MALE));
            village.addBuilding(new Dormitory(30, 5, Sex.FEMALE));
            village.addBuilding(new Enclosure(40, 5));
            village.addBuilding(new Storehouse(15, 0));

            CharacterFactory factory = new CharacterFactory(random);
            for (int i = 0; i < 5; i++) {
                Character c = factory.createRandom();
                village.register(c, confectionery);
            }
        } catch (VillageException e) {
            System.out.println(e.getMessage());
        }
    }
}