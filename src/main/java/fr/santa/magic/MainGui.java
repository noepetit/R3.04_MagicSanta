package fr.santa.magic;

import fr.santa.magic.building.ClockTower;
import fr.santa.magic.character.werewolf.Colony;
import fr.santa.magic.ui.Menu;
import fr.santa.magic.ui.VillageWindow;
import fr.santa.magic.village.GameClock;
import fr.santa.magic.village.Santa;
import fr.santa.magic.village.Village;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import java.util.Random;
import java.util.Scanner;

/**
 * Starts the game with the graphical interface instead of the console menu.
 */
public class MainGui {

    /**
     * Starts the game in a window.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException e) {
            // the default look stays in place
        }
        SwingUtilities.invokeLater(MainGui::startGame);
    }

    /**
     * Builds a new village and opens its window. Also used to play again.
     */
    static void startGame() {
        Random random = new Random();
        GameClock clock = new GameClock();
        Colony colony = new Colony(random);
        ClockTower clockTower = new ClockTower(20, 5, clock);
        Village village = new Village(1000, 100, colony, clock, clockTower);
        Santa santa = new Santa();
        Menu windowMenu = new Menu(new Scanner(""), santa, village) {
            @Override
            public void playTurn() {
                // Santa plays with the window's buttons, not with the console
            }
        };
        Simulation simulation = new Simulation(village, colony, clock, santa, windowMenu, random);

        Main.setUpStartingVillage(village, clockTower, random);

        new VillageWindow(village, santa, clock, simulation, MainGui::startGame).setVisible(true);
    }
}
