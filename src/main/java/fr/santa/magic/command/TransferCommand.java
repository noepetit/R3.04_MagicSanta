package fr.santa.magic.command;

import fr.santa.magic.building.Building;
import fr.santa.magic.character.Character;
import fr.santa.magic.exception.VillageException;
import fr.santa.magic.village.Village;

/**
 * Moves a character to another building, costs one action.
 */
public class TransferCommand implements SantaCommand {
    private final Village village;
    private final Character character;
    private final Building from;
    private final Building to;

    /**
     * Creates a command that moves a character between two buildings.
     *
     * @param village the village where the move happens
     * @param character the character to move
     * @param from the building it leaves
     * @param to the building it enters
     */
    public TransferCommand(Village village, Character character, Building from, Building to) {
        this.village = village;
        this.character = character;
        this.from = from;
        this.to = to;
    }

    @Override
    public void execute() throws VillageException {
        village.move(character, from, to);
    }

    @Override
    public int getCost() {
        return 1;
    }

    @Override
    public String getDescription() {
        return "Transférer " + character.getName();
    }
}