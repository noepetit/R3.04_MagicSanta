package fr.santa.magic.command;

import fr.santa.magic.exception.VillageException;

/**
 * An action Santa can take, with its own cost.
 */
public interface SantaCommand {
    /**
     * Runs the action.
     *
     * @throws VillageException if a village rule refuses the action
     */
    void execute() throws VillageException;
    /**
     * Returns the number of actions this command costs.
     *
     * @return the cost
     */
    int getCost();
    /**
     * Returns a short description of the command.
     *
     * @return the description
     */
    String getDescription();
}