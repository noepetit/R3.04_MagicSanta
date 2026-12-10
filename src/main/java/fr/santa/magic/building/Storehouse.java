package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.food.FoodKind;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * Storehouse that keeps a limited quantity of each kind of food. No character is allowed in,
 * and it never needs maintenance.
 */
public class Storehouse extends Building {
    private final EnumMap<FoodKind, Integer> stock = new EnumMap<>(FoodKind.class);
    private final int maxPerFood;

    /**
     * Creates an empty storehouse with the default limit per kind of food.
     *
     * @param area     the building area
     * @param capacity the maximum number of occupants (always unused: nobody enters)
     */
    public Storehouse(int area, int capacity) {
        this(area, capacity, GameConfig.STOREHOUSE_MAX_PER_FOOD);
    }

    /**
     * Creates an empty storehouse with a custom limit per kind of food.
     *
     * @param area       the building area
     * @param capacity   the maximum number of occupants (always unused: nobody enters)
     * @param maxPerFood the maximum quantity stored for each kind of food
     */
    public Storehouse(int area, int capacity, int maxPerFood) {
        super(area, capacity);
        this.maxPerFood = maxPerFood;
        for (FoodKind kind : FoodKind.values()) {
            this.stock.put(kind, 0);
        }
    }

    /**
     * Nobody may enter.
     *
     * @param c the character who wants to enter
     * @return always {@code false}
     */
    @Override
    protected boolean canWelcome(Character c) {
        return false;
    }

    /**
     * Adds food to the stock, without going over the limit.
     *
     * @param kind     the kind of food to store
     * @param quantity the quantity to add
     * @return the quantity really stored (less than asked if the limit is reached)
     * @throws IllegalArgumentException if the quantity is negative
     */
    public int store(FoodKind kind, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("The quantity cannot be negative");
        }
        int current = this.stock.get(kind);
        int stored = Math.min(quantity, this.maxPerFood - current);
        this.stock.put(kind, current + stored);
        return stored;
    }

    /**
     * Takes one unit of a kind of food.
     *
     * @param kind the kind of food to take
     * @return {@code true} if there was some left and one unit was taken
     */
    public boolean take(FoodKind kind) {
        if (!hasFood(kind)) {
            return false;
        }
        this.stock.put(kind, this.stock.get(kind) - 1);
        return true;
    }

    /**
     * Checks whether a kind of food is in stock.
     *
     * @param kind the kind of food
     * @return {@code true} if at least one unit of this kind is in stock
     */
    public boolean hasFood(FoodKind kind) {
        return this.stock.get(kind) > 0;
    }

    /**
     * Returns the quantity of a kind of food in stock.
     *
     * @param kind the kind of food
     * @return the quantity of this kind in stock
     */
    public int getQuantity(FoodKind kind) {
        return this.stock.get(kind);
    }

    /**
     * Returns the limit per kind of food.
     *
     * @return the maximum quantity stored for each kind of food
     */
    public int getMaxPerFood() {
        return this.maxPerFood;
    }

    /**
     * Lists the kinds of food that are in stock, going through the stock with an {@link Iterator}.
     *
     * @return the kinds with at least one unit left, in the order of {@link FoodKind}
     */
    public List<FoodKind> getAvailableKinds() {
        List<FoodKind> available = new ArrayList<>();
        Iterator<Map.Entry<FoodKind, Integer>> it = this.stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<FoodKind, Integer> entry = it.next();
            if (entry.getValue() > 0) {
                available.add(entry.getKey());
            }
        }
        return available;
    }

    /**
     * Returns the stock.
     *
     * @return a read-only copy of the stock, quantity by kind of food
     */
    public Map<FoodKind, Integer> getStock() {
        return Collections.unmodifiableMap(new EnumMap<>(this.stock));
    }

    /**
     * Describes the storehouse and its stock.
     *
     * @return a readable description of the storehouse
     */
    @Override
    public String toString() {
        return super.toString() + " stock " + this.stock;
    }
}