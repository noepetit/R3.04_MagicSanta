package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.food.BarleySugar;
import fr.santa.magic.food.Biscuit;
import fr.santa.magic.food.Candy;
import fr.santa.magic.food.Food;
import fr.santa.magic.food.FoodKind;
import fr.santa.magic.food.HotChocolate;
import fr.santa.magic.food.Marshmallow;
import fr.santa.magic.food.Oatmeal;

import java.util.List;

/**
 * Every active and hungry occupant eats once, taking the most nourishing food
 * still available in any storehouse of the village. If every storehouse is empty, nobody eats.
 */
public class EatActivity implements Activity {
    private final List<Storehouse> storehouses;

    /**
     * Creates an eat activity that takes food from the given storehouses.
     *
     * @param storehouses the storehouses where the food is taken
     */
    public EatActivity(List<Storehouse> storehouses) {
        this.storehouses = List.copyOf(storehouses);
    }

    @Override
    public void perform(Building building) {
        for (Character c : building.getOccupants()) {
            if (c.isActive() && c.getFoodBar() < GameConfig.MAX_STAT) {
                Food food = takeBestFood();
                if (food == null) {
                    return;
                }
                c.eat(food);
            }
        }
    }

    /**
     * Takes one unit of the most nourishing food found in the storehouses.
     *
     * @return the food taken, or {@code null} if every storehouse is empty
     */
    private Food takeBestFood() {
        Food best = null;
        Storehouse source = null;
        for (Storehouse storehouse : this.storehouses) {
            for (FoodKind kind : storehouse.getAvailableKinds()) {
                Food food = createFood(kind);
                if (best == null || food.getNutritionalValue() > best.getNutritionalValue()) {
                    best = food;
                    source = storehouse;
                }
            }
        }
        if (best != null) {
            source.take(best.getKind());
        }
        return best;
    }

    /**
     * Creates a portion of food of the given kind.
     *
     * @param kind the kind of food
     * @return a new portion of this food
     */
    private static Food createFood(FoodKind kind) {
        return switch (kind) {
            case BISCUIT -> new Biscuit();
            case HOT_CHOCOLATE -> new HotChocolate();
            case MARSHMALLOW -> new Marshmallow();
            case OATMEAL -> new Oatmeal();
            case BARLEY_SUGAR -> new BarleySugar();
            case CANDY -> new Candy();
        };
    }
}