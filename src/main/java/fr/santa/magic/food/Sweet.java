package fr.santa.magic.food;

/** Represents a sweet treat with little nutritional value. */
public abstract class Sweet extends Food {
    /**
     * Creates a sweet.
     *
     * @param foodType whether the sweet is solid or liquid
     * @param nutritionalValue the amount added to the food bar when eaten
     */
    public Sweet(FoodType foodType, int nutritionalValue) {
        super(foodType, nutritionalValue);
    }
}
