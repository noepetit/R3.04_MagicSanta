package fr.santa.magic.building;

import fr.santa.magic.character.Sex;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.food.FoodKind;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the stock of the storehouse and how characters eat from it.
 */
public class StorehouseStockTest {

    @Test
    public void newStorehouseIsEmpty() {
        Storehouse s = new Storehouse(50, 10);
        for (FoodKind kind : FoodKind.values()) {
            assertFalse(s.hasFood(kind));
        }
        assertTrue(s.getAvailableKinds().isEmpty());
    }

    @Test
    public void stockNeverExceedsLimit() {
        Storehouse s = new Storehouse(50, 10, 5);
        assertEquals(3, s.store(FoodKind.BISCUIT, 3));
        assertEquals(2, s.store(FoodKind.BISCUIT, 10));
        assertEquals(5, s.getQuantity(FoodKind.BISCUIT));
        assertEquals(0, s.store(FoodKind.BISCUIT, 1));
    }

    @Test
    public void takeRemovesOneUnit() {
        Storehouse s = new Storehouse(50, 10);
        s.store(FoodKind.CANDY, 1);
        assertTrue(s.take(FoodKind.CANDY));
        assertFalse(s.take(FoodKind.CANDY));
        assertEquals(0, s.getQuantity(FoodKind.CANDY));
    }

    @Test
    public void negativeQuantityIsRefused() {
        Storehouse s = new Storehouse(50, 10);
        assertThrows(IllegalArgumentException.class, () -> s.store(FoodKind.OATMEAL, -1));
    }

    @Test
    public void storehouseIsNotMaintainable() {
        assertFalse(new Storehouse(50, 10) instanceof Maintainable);
    }

    @Test
    public void characterEatsMostNourishingFood() throws Exception {
        Storehouse s = new Storehouse(50, 10);
        s.store(FoodKind.CANDY, 5);
        s.store(FoodKind.OATMEAL, 1);
        Confectionery c = new Confectionery(50, 10, List.of(s));
        Sprite sprite = new Sprite("Jerry", Sex.MALE, 20);
        sprite.increaseOrDecreaseFoodBar(-GameConfig.MAX_STAT);
        c.welcome(sprite);

        c.performActivities();

        assertEquals(GameConfig.OATMEAL_NUTRITION, sprite.getFoodBar());
        assertEquals(0, s.getQuantity(FoodKind.OATMEAL));
        assertEquals(5, s.getQuantity(FoodKind.CANDY));
    }

    @Test
    public void nobodyEatsWhenStorehousesAreEmpty() throws Exception {
        Storehouse s = new Storehouse(50, 10);
        Confectionery c = new Confectionery(50, 10, List.of(s));
        Sprite sprite = new Sprite("Jerry", Sex.MALE, 20);
        int before = sprite.getFoodBar();
        c.welcome(sprite);

        c.performActivities();

        assertEquals(before, sprite.getFoodBar());
    }

    @Test
    public void restingCharacterDoesNotEat() throws Exception {
        Storehouse s = new Storehouse(50, 10);
        s.store(FoodKind.BISCUIT, 1);
        Confectionery c = new Confectionery(50, 10, List.of(s));
        Sprite sprite = new Sprite("Jerry", Sex.MALE, 20);
        sprite.rest();
        c.welcome(sprite);

        c.performActivities();

        assertEquals(1, s.getQuantity(FoodKind.BISCUIT));
    }
}