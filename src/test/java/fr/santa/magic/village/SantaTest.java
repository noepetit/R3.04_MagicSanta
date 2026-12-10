package fr.santa.magic.village;

import fr.santa.magic.building.Building;
import fr.santa.magic.command.ExamineCommand;
import fr.santa.magic.command.SantaCommand;
import fr.santa.magic.exception.NoActionLeftException;
import fr.santa.magic.exception.VillageException;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests Santa's action budget.
 */
public class SantaTest {

    private SantaCommand paidAction() {
        return new SantaCommand() {
            @Override
            public void execute() {
            }

            @Override
            public int getCost() {
                return 1;
            }

            @Override
            public String getDescription() {
                return "Action payante";
            }
        };
    }

    @Test
    public void fourthPaidActionIsRefusedButExamineStillWorks() throws VillageException {
        Santa santa = new Santa();

        santa.execute(paidAction());
        santa.execute(paidAction());
        santa.execute(paidAction());

        assertThrows(NoActionLeftException.class, () -> santa.execute(paidAction()));
        assertDoesNotThrow(() -> santa.execute(new ExamineCommand(new Building(50, 10) {})));
    }
}