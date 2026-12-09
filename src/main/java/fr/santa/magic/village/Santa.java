package fr.santa.magic.village;

import fr.santa.magic.command.SantaCommand;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.exception.NoActionLeftException;
import fr.santa.magic.exception.VillageException;

/**
 * Spends Santa's per-turn action budget on commands.
 */
public class Santa {
    private int actionsLeft;

    public Santa() {
        resetActions();
    }

    public void resetActions() {
        actionsLeft = GameConfig.SANTA_ACTIONS;
    }

    public int getActionsLeft() {
        return actionsLeft;
    }

    /**
     * Runs a command if its cost fits the remaining budget; only spends an action if it succeeds.
     * @param cmd command to run
     * @throws VillageException if the command itself fails, or NoActionLeftException if the budget is too low
     */
    public void execute(SantaCommand cmd) throws VillageException {
        if (cmd.getCost() > actionsLeft) {
            throw new NoActionLeftException("Plus assez d'actions pour " + cmd.getDescription());
        }
        cmd.execute();
        actionsLeft -= cmd.getCost();
    }
}