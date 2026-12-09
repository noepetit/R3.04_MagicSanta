package fr.santa.magic.food;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
