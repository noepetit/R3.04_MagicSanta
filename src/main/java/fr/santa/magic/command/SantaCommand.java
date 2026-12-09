package fr.santa.magic.command;

import fr.santa.magic.exception.VillageException;

/**
 * An action Santa can take, with its own cost.
 */
public interface SantaCommand {
    void execute() throws VillageException;
    int getCost();
    String getDescription();
}