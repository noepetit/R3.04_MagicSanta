package fr.santa.magic.food;

/**
 * Represents food that a character can eat to fill its food bar.
 */
public abstract class Food {
    private final FoodType foodType;
    private final int nutritionalValue;

    /**
     * Creates food.
     *
     * @param foodType whether the food is solid or liquid
     * @param nutritionalValue the amount added to the food bar when eaten
     */
    public Food(FoodType foodType, int nutritionalValue) {
        this.foodType = foodType;
        this.nutritionalValue = nutritionalValue;
    }

    /**
     * Returns whether the food is solid or liquid.
     *
     * @return the type of the food
     */
    public FoodType getFoodType() {
        return this.foodType;
    }

    /**
     * Returns the amount added to the food bar when eaten.
     *
     * @return the nutritional value
     */
    public int getNutritionalValue() {
        return this.nutritionalValue;
    }

    /**
     * Returns the kind of the food, used as a key in the reserve.
     *
     * @return the kind of the food
     */
    public abstract FoodKind getKind();
}
