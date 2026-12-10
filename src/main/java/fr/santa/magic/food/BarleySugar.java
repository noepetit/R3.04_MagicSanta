package fr.santa.magic.food;

import fr.santa.magic.config.GameConfig;

/** Represents a barley sugar, a sweet with little nutritional value. */
public class BarleySugar extends Sweet {
    /**
     * Creates a portion of barley sugar.
     */
    public BarleySugar() {
        super(FoodType.SOLID, GameConfig.BARLEY_SUGAR_NUTRITION);
    }

    @Override
    public FoodKind getKind() {
        return FoodKind.BARLEY_SUGAR;
    }
}
