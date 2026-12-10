package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.exception.MaintenanceRefusedException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the dirt and the maintenance of buildings.
 */
public class MaintainableBuildingTest {

    private Workshop dirtyWorkshop() {
        Workshop w = new Workshop(50, 10);
        w.getDirtier();
        w.getDirtier();
        return w;
    }

    @Test
    public void buildingGetsDirtierStepByStep() {
        Workshop w = new Workshop(50, 10);
        w.getDirtier();
        assertEquals(Cleanliness.CORRECT, w.getCleanliness());
        w.getDirtier();
        assertEquals(Cleanliness.BAD, w.getCleanliness());
        w.getDirtier();
        assertEquals(Cleanliness.BAD, w.getCleanliness());
    }

    @Test
    public void onlyDirtyBuildingNeedsMaintenance() {
        Workshop w = new Workshop(50, 10);
        assertFalse(w.needsMaintenance());
        assertTrue(dirtyWorkshop().needsMaintenance());
    }

    @Test
    public void maintenanceMakesBuildingClean() throws Exception {
        Workshop w = dirtyWorkshop();
        w.maintain();
        assertEquals(Cleanliness.GOOD, w.getCleanliness());
    }

    @Test
    public void maintenanceRefusedWhenOccupied() throws Exception {
        Workshop w = dirtyWorkshop();
        w.welcome(new Sprite("Jerry", Sex.MALE, 20));
        assertThrows(MaintenanceRefusedException.class, w::maintain);
        assertEquals(Cleanliness.BAD, w.getCleanliness());
    }

    @Test
    public void maintenanceRefusedWhenNotDirtyEnough() {
        Workshop w = new Workshop(50, 10);
        w.getDirtier();
        assertThrows(MaintenanceRefusedException.class, w::maintain);
    }

    @Test
    public void playgroundGetsDirtyFaster() {
        assertEquals(GameConfig.PLAYGROUND_DIRT_CHANCE, new Playground(50, 10).getDirtChance());
        assertTrue(new Playground(50, 10).getDirtChance() > new Workshop(50, 10).getDirtChance());
    }

    @Test
    public void storehouseIsNotMaintainable() {
        assertFalse(new Storehouse(50, 10) instanceof Maintainable);
        assertFalse(new SantaHouse(50, 10) instanceof Maintainable);
    }
}
