package fr.santa.magic.food;

/** Represents a sweet treat with little nutritional value. */
public abstract class Sweet extends Food {
    public Sweet(FoodType foodType, int nutritionalValue) {
        super(foodType, nutritionalValue);
    }
}
