package fr.santa.magic.food;

import fr.santa.magic.config.GameConfig;

/** Represents a candy, a sweet with little nutritional value. */
public class Candy extends Sweet {
    /**
     * Creates a portion of candy.
     */
    public Candy() {
        super(FoodType.SOLID, GameConfig.CANDY_NUTRITION);
    }

    @Override
    public FoodKind getKind() {
        return FoodKind.CANDY;
    }
}
