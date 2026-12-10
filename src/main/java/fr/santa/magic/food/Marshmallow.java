package fr.santa.magic.food;

import fr.santa.magic.config.GameConfig;

/** Represents a marshmallow, a small treat. */
public class Marshmallow extends Food {
    /**
     * Creates a portion of marshmallow.
     */
    public Marshmallow() {
        super(FoodType.SOLID, GameConfig.MARSHMALLOW_NUTRITION);
    }

    @Override
    public FoodKind getKind() {
        return FoodKind.MARSHMALLOW;
    }
}
