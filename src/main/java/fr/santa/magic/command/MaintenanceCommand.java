package fr.santa.magic.command;

import fr.santa.magic.building.Maintainable;
import fr.santa.magic.exception.VillageException;

/**
 * Cleans a building, costs one action.
 */
public class MaintenanceCommand implements SantaCommand {
    private final Maintainable building;

    /**
     * Creates a command that cleans a building.
     *
     * @param building the building to clean
     */
    public MaintenanceCommand(Maintainable building) {
        this.building = building;
    }

    @Override
    public void execute() throws VillageException {
        building.maintain();
    }

    @Override
    public int getCost() {
        return 1;
    }

    @Override
    public String getDescription() {
        return "Entretenir " + building;
    }
}