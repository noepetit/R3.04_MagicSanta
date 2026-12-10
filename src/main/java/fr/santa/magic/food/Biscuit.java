package fr.santa.magic.food;

import fr.santa.magic.config.GameConfig;

/** Represents a biscuit, a light solid snack. */
public class Biscuit extends Food {
    /**
     * Creates a portion of biscuit.
     */
    public Biscuit() {
        super(FoodType.SOLID, GameConfig.BISCUIT_NUTRITION);
    }

    @Override
    public FoodKind getKind() {
        return FoodKind.BISCUIT;
    }
}
