package fr.santa.magic.food;

import fr.santa.magic.config.GameConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the kind and nutritional value of each food.
 */
public class FoodTest {

    private final Food food = new Food(FoodType.LIQUID, 3) {
        @Override
        public FoodKind getKind() {
            return FoodKind.BISCUIT;
        }
    };

    @Test
    public void testFoodCreation() {
        assertEquals(FoodType.LIQUID, this.food.getFoodType());
        assertEquals(3, food.getNutritionalValue());
    }

    /**
     * Checks the kind and value of a biscuit.
     */
    @Test
    public void biscuitHasRightKindAndValue() {
        Food biscuit = new Biscuit();

        assertEquals(FoodKind.BISCUIT, biscuit.getKind());
        assertEquals(GameConfig.BISCUIT_NUTRITION, biscuit.getNutritionalValue());
    }

    /**
     * Checks the kind and value of a hot chocolate.
     */
    @Test
    public void hotChocolateHasRightKindAndValue() {
        Food hotChocolate = new HotChocolate();

        assertEquals(FoodKind.HOT_CHOCOLATE, hotChocolate.getKind());
        assertEquals(GameConfig.HOT_CHOCOLATE_NUTRITION, hotChocolate.getNutritionalValue());
    }

    /**
     * Checks the kind and value of a marshmallow.
     */
    @Test
    public void marshmallowHasRightKindAndValue() {
        Food marshmallow = new Marshmallow();

        assertEquals(FoodKind.MARSHMALLOW, marshmallow.getKind());
        assertEquals(GameConfig.MARSHMALLOW_NUTRITION, marshmallow.getNutritionalValue());
    }

    /**
     * Checks the kind and value of an oatmeal.
     */
    @Test
    public void oatmealHasRightKindAndValue() {
        Food oatmeal = new Oatmeal();

        assertEquals(FoodKind.OATMEAL, oatmeal.getKind());
        assertEquals(GameConfig.OATMEAL_NUTRITION, oatmeal.getNutritionalValue());
    }

    /**
     * Checks the kind and value of a barley sugar.
     */
    @Test
    public void barleySugarHasRightKindAndValue() {
        Food barleySugar = new BarleySugar();

        assertEquals(FoodKind.BARLEY_SUGAR, barleySugar.getKind());
        assertEquals(GameConfig.BARLEY_SUGAR_NUTRITION, barleySugar.getNutritionalValue());
    }

    /**
     * Checks the kind and value of a candy.
     */
    @Test
    public void candyHasRightKindAndValue() {
        Food candy = new Candy();

        assertEquals(FoodKind.CANDY, candy.getKind());
        assertEquals(GameConfig.CANDY_NUTRITION, candy.getNutritionalValue());
    }

    /**
     * Checks that a real meal feeds more than any sweet.
     */
    @Test
    public void oatmealFeedsMoreThanSweets() {
        Food oatmeal = new Oatmeal();
        Food candy = new Candy();
        Food barleySugar = new BarleySugar();

        assertTrue(oatmeal.getNutritionalValue() > candy.getNutritionalValue());
        assertTrue(oatmeal.getNutritionalValue() > barleySugar.getNutritionalValue());
    }
}

