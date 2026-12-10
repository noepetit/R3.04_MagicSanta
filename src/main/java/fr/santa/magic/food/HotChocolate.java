package fr.santa.magic.food;

import fr.santa.magic.config.GameConfig;

/** Represents a cup of hot chocolate, a liquid food. */
public class HotChocolate extends Food {
    /**
     * Creates a portion of hot chocolate.
     */
    public HotChocolate() {
        super(FoodType.LIQUID, GameConfig.HOT_CHOCOLATE_NUTRITION);
    }

    @Override
    public FoodKind getKind() {
        return FoodKind.HOT_CHOCOLATE;
    }
}
