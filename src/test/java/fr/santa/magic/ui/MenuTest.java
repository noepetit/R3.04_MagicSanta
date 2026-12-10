package fr.santa.magic.ui;

import fr.santa.magic.building.ClockTower;
import fr.santa.magic.character.werewolf.Colony;
import fr.santa.magic.village.GameClock;
import fr.santa.magic.village.Santa;
import fr.santa.magic.village.Village;

import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests the console menu.
 */
public class MenuTest {

    @Test
    public void readChoiceSkipsLettersAndReturnsTheNumber() {
        GameClock clock = new GameClock();
        Village village = new Village(1000, 1000, new Colony(new Random(42)), clock, new ClockTower(20, 5, clock));
        Menu menu = new Menu(new Scanner("abc\n2\n"), new Santa(), village);

        assertEquals(2, menu.readChoice());
    }
}