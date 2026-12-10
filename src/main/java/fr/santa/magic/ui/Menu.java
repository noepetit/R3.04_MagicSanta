package fr.santa.magic.ui;

import fr.santa.magic.building.Building;
import fr.santa.magic.building.Maintainable;
import fr.santa.magic.character.Character;
import fr.santa.magic.command.DisplayVillageCommand;
import fr.santa.magic.command.ExamineCommand;
import fr.santa.magic.command.MaintenanceCommand;
import fr.santa.magic.command.SantaCommand;
import fr.santa.magic.command.TransferCommand;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.exception.VillageException;
import fr.santa.magic.village.Santa;
import fr.santa.magic.village.Village;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Lets the player choose Santa's actions at the keyboard; every display of the game goes through here.
 */
public class Menu {

    private final Scanner scanner;
    private final Santa santa;
    private final Village village;

    /**
     * Creates a console menu.
     *
     * @param scanner the scanner that reads the player's choices
     * @param santa Santa, who runs the commands
     * @param village the village played
     */
    public Menu(Scanner scanner, Santa santa, Village village) {
        this.scanner = scanner;
        this.santa = santa;
        this.village = village;
    }

    /**
     * Displays Santa's actions and the actions left.
     */
    private void displayActions() {
        System.out.println("1. Examiner un bâtiment (coût 0)");
        System.out.println("2. Afficher le village (coût 0)");
        System.out.println("3. Entretenir un bâtiment (coût 1)");
        System.out.println("4. Transférer un personnage (coût 1)");
        System.out.println("5. Fin du tour");
        System.out.println("Actions restantes : " + santa.getActionsLeft());
    }

    /**
     * Builds and runs the command chosen by the player.
     *
     * @param choice the number of the chosen action
     */
    private void runAction(int choice) {
        try {
            SantaCommand cmd = switch (choice) {
                case 1 -> new ExamineCommand(chooseFromList(village.getBuildings()));
                case 2 -> new DisplayVillageCommand(village);
                case 3 -> new MaintenanceCommand(chooseMaintainable());
                case 4 -> buildTransferCommand();
                default -> null;
            };
            santa.execute(cmd);
        } catch (VillageException e) {
            System.out.println(e.getMessage());
        }
    }


    /**
     * Asks the player for a character and a destination.
     *
     * @return the transfer command
     */
    private SantaCommand buildTransferCommand() {
        Character character = chooseFromList(village.getAllCharacters());
        Building from = village.findBuildingOf(character);
        Building to = chooseFromList(village.getBuildings());
        return new TransferCommand(village, character, from, to);
    }

    /**
     * Asks the player to choose a maintainable building.
     *
     * @return the chosen building
     */
    private Maintainable chooseMaintainable() {
        List<Maintainable> maintainables = new ArrayList<>();
        for (Building b : village.getBuildings()) {
            if (b instanceof Maintainable m) {
                maintainables.add(m);
            }
        }
        return chooseFromList(maintainables);
    }

    /**
     * Displays a numbered list and asks the player to choose an item.
     *
     * @param items the items to choose from
     * @param <T> the type of the items
     * @return the chosen item
     */
    private <T> T chooseFromList(List<T> items) {
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
        while (true) {
            int choice = readChoice();
            if (choice >= 1 && choice <= items.size()) {
                return items.get(choice - 1);
            }
            System.out.println("Choix invalide.");
        }
    }

    /**
     * Reads an integer, clearing and re-asking on anything else instead of crashing.
     * @return the integer typed by the player
     */
    int readChoice() {
        while (true) {
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                scanner.nextLine();
            }
        }
    }

    /**
     * Plays Santa's turn: repeats action choices until the player ends it.
     */
    public void playTurn() {
        SantaTimer timer = new SantaTimer(GameConfig.SANTA_TURN_SECONDS);
        Thread clock = new Thread(timer);
        clock.start();

        while (true) {
            displayActions();
            int choice = readChoice();
            if (timer.isTimeUp() || choice == 5) {
                clock.interrupt();
                return;
            }
            if (choice < 1 || choice > 4) {
                System.out.println("Choix invalide.");
                continue;
            }
            runAction(choice);
        }
    }
}