package fr.santa.magic.command;

import fr.santa.magic.building.Building;

/**
 * Looks at a building (free), has no effect on the model.
 */
public class ExamineCommand implements SantaCommand {
    private final Building building;

    /**
     * Creates a command that examines a building.
     *
     * @param building the building to examine
     */
    public ExamineCommand(Building building) {
        this.building = building;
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
        return "Examiner " + building;
    }
}