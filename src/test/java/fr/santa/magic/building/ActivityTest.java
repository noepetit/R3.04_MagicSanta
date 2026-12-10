package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.creature.Reindeer;
import fr.santa.magic.character.humanoid.Fairy;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.character.humanoid.Visitor;
import fr.santa.magic.config.GameConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the activities that buildings give to their occupants.
 */
public class ActivityTest {

    @Test
    public void spriteInWorkshopGainsWorkMagic() throws Exception {
        Workshop w = new Workshop(50, 10);
        Sprite sprite = new Sprite("Jerry", Sex.MALE, 20);
        w.welcome(sprite);
        int before = sprite.getChristmasMagic();
        w.performActivities();
        assertEquals(before + GameConfig.WORK_MAGIC_GAIN, sprite.getChristmasMagic());
    }

    @Test
    public void reindeerAtMagicSchoolDoesNothing() throws Exception {
        MagicSchool school = new MagicSchool(50, 10);
        Reindeer reindeer = new Reindeer("Rudolph", Sex.MALE, 5);
        school.welcome(reindeer);
        int magic = reindeer.getChristmasMagic();
        int fatigue = reindeer.getFatigue();
        school.performActivities();
        assertEquals(magic, reindeer.getChristmasMagic());
        assertEquals(fatigue, reindeer.getFatigue());
    }

    @Test
    public void fairyAtMagicSchoolIsFantastic() throws Exception {
        MagicSchool school = new MagicSchool(50, 10);
        Fairy fairy = new Fairy("Clochette", Sex.FEMALE, 20);
        school.welcome(fairy);
        int before = fairy.getChristmasMagic();
        school.performActivities();
        assertEquals(before + GameConfig.FANTASTIC_MAGIC_GAIN, fairy.getChristmasMagic());
    }

    @Test
    public void visitorHasFunEvenInWorkshop() throws Exception {
        Workshop w = new Workshop(50, 10);
        Visitor child = new Visitor("Tom", Sex.MALE, 8);
        w.welcome(child);
        int before = child.getChristmasMagic();
        w.performActivities();
        assertEquals(before + 2 * GameConfig.FUN_MAGIC_GAIN, child.getChristmasMagic());
    }

    @Test
    public void visitorHasFunOnlyOnceAtPlayground() throws Exception {
        Playground p = new Playground(50, 10);
        Visitor child = new Visitor("Tom", Sex.MALE, 8);
        p.welcome(child);
        int before = child.getChristmasMagic();
        p.performActivities();
        assertEquals(before + 2 * GameConfig.FUN_MAGIC_GAIN, child.getChristmasMagic());
    }

    /**
     * Checks that dormitory activities leave fatigue unchanged.
     */
    @Test
    public void dormitoryActivitiesDoNotChangeFatigue() throws Exception {
        Dormitory d = new Dormitory(50, 10, Sex.FEMALE);
        Fairy fairy = new Fairy("Clochette", Sex.FEMALE, 20);
        d.welcome(fairy);
        fairy.increaseOrDecreaseFatigue(50);
        int before = fairy.getFatigue();
        d.performActivities();
        assertEquals(before, fairy.getFatigue());
    }

    @Test
    public void santaHouseHasNoActivity() {
        assertTrue(new SantaHouse(50, 10).getActivities().isEmpty());
    }
}