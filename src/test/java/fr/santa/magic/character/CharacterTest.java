package fr.santa.magic.character;

import fr.santa.magic.food.Food;
import fr.santa.magic.food.FoodType;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.character.humanoid.Visitor;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.food.Biscuit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CharacterTest {

    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    private Visitor newVisitor() {
        return new Visitor("Tom", Sex.MALE, 9);
    }

    @Test
    public void testFoodCreation() {
        Food food = new Food(FoodType.SOLID, 3) {};

        assertEquals(FoodType.SOLID, food.getFoodType());
        assertEquals(3.0f, food.getNutritionalValue(), 0.001f);
    }

    @Test
    public void newCharacterStartsWithConfigValues() {
        Sprite sprite = newSprite();

        assertEquals(GameConfig.START_HUNGER, sprite.getFoodBar());
        assertEquals(GameConfig.START_FATIGUE, sprite.getFatigue());
        assertEquals(GameConfig.START_MAGIC, sprite.getChristmasMagic());
        assertTrue(sprite.isActive());
    }

    @Test
    public void magicIncreases() {
        Sprite sprite = newSprite();

        sprite.increaseChristmasMagic(5);

        assertEquals(GameConfig.START_MAGIC + 5, sprite.getChristmasMagic());
    }

    @Test
    public void magicDecreases() {
        Sprite sprite = newSprite();

        sprite.decreaseChristmasMagic(5);

        assertEquals(GameConfig.START_MAGIC - 5, sprite.getChristmasMagic());
    }

    @Test
    public void magicNeverGoesAboveMax() {
        Sprite sprite = newSprite();

        sprite.increaseChristmasMagic(1000);

        assertEquals(GameConfig.MAX_STAT, sprite.getChristmasMagic());
    }

    @Test
    public void magicNeverGoesBelowMin() {
        Sprite sprite = newSprite();

        sprite.decreaseChristmasMagic(1000);

        assertEquals(GameConfig.MIN_STAT, sprite.getChristmasMagic());
    }

    @Test
    public void restMakesCharacterInactive() {
        Sprite sprite = newSprite();

        sprite.rest();

        assertFalse(sprite.isActive());
    }

    @Test
    public void startActivityMakesCharacterActiveAgain() {
        Sprite sprite = newSprite();
        sprite.rest();

        sprite.startActivity();

        assertTrue(sprite.isActive());
    }

    @Test
    public void activeCharacterEatsWithoutGoingAboveMax() {
        Sprite sprite = newSprite();

        sprite.eat(new Biscuit());

        assertEquals(GameConfig.MAX_STAT, sprite.getFoodBar());
    }

    @Test
    public void restingCharacterDoesNotEat() {
        Sprite sprite = newSprite();
        sprite.rest();
        int before = sprite.getFoodBar();

        sprite.eat(new Biscuit());

        assertEquals(before, sprite.getFoodBar());
    }

    @Test
    public void visitorDoublesGains() {
        Visitor visitor = newVisitor();

        visitor.increaseChristmasMagic(5);

        assertEquals(GameConfig.START_MAGIC + 10, visitor.getChristmasMagic());
    }

    @Test
    public void visitorDoesNotDoubleLosses() {
        Visitor visitor = newVisitor();

        visitor.decreaseChristmasMagic(5);

        assertEquals(GameConfig.START_MAGIC - 5, visitor.getChristmasMagic());
    }
    // test GAIN visitor :
    @Test
    public void visitorGainsDoubleWhenHavingFun() {
        Visitor visitor = newVisitor();

        visitor.haveFun();

        assertEquals(GameConfig.START_MAGIC + 2 * GameConfig.FUN_MAGIC_GAIN, visitor.getChristmasMagic());
    }

    // test GAIN sprite :
    @Test
    public void spriteGainsWhenHavingFun() {
        Sprite sprite = newSprite();

        sprite.haveFun();

        assertEquals(GameConfig.START_MAGIC + GameConfig.FUN_MAGIC_GAIN, sprite.getChristmasMagic());
    }

    @Test
    public void spriteGainsWhenWork() {
        Sprite sprite = newSprite();

        sprite.work();

        assertEquals(GameConfig.START_MAGIC + GameConfig.WORK_MAGIC_GAIN, sprite.getChristmasMagic());
    }

}