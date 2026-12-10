package fr.santa.magic.command;

import fr.santa.magic.village.Village;

/**
 * Looks at the whole village (free), has no effect on the model.
 */
public class DisplayVillageCommand implements SantaCommand {
    private final Village village;

    /**
     * Creates a command that displays the village.
     *
     * @param village the village to display
     */
    public DisplayVillageCommand(Village village) {
        this.village = village;
    }

    @Override
    public void execute() {
    }

    @Override
    public int getCost() {
        return 0;
    }

    @Override
    public String getDescription() {
        return "Afficher le village";
    }
}