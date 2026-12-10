package fr.santa.magic.food;

import fr.santa.magic.config.GameConfig;

/** Represents a bowl of oatmeal, a real meal that fills the food bar the most. */
public class Oatmeal extends Food {
    /**
     * Creates a portion of oatmeal.
     */
    public Oatmeal() {
        super(FoodType.SOLID, GameConfig.OATMEAL_NUTRITION);
    }

    @Override
    public FoodKind getKind() {
        return FoodKind.OATMEAL;
    }
}
