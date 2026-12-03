package fr.santa.magic.character;

import fr.santa.magic.character.creature.Werewolf;
import fr.santa.magic.character.humanoid.Elf;
import fr.santa.magic.character.humanoid.Fairy;
import fr.santa.magic.food.Food;
import fr.santa.magic.food.FoodType;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.character.humanoid.Visitor;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.food.Biscuit;
import fr.santa.magic.character.werewolf.AgeCategory;
import fr.santa.magic.character.werewolf.Rank;

import org.junit.jupiter.api.Test;
import village.GameClock;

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

    private Fairy newFairy(){return new Fairy("Noemi", Sex.FEMALE, 34);}

    private Werewolf newWerewolf(){return new Werewolf("Alan", Sex.MALE, 24);}

    private Elf newElf(){return  new Elf("Jacques", Sex.MALE, 57); }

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

        boolean performed = visitor.haveFun();

        assertEquals(GameConfig.START_MAGIC + 2 * GameConfig.FUN_MAGIC_GAIN, visitor.getChristmasMagic());
        assertTrue(performed);
    }

    // test GAIN sprite :
    @Test
    public void spriteGainsWhenHavingFun() {
        Sprite sprite = newSprite();

        boolean performed = sprite.haveFun();

        assertEquals(GameConfig.START_MAGIC + GameConfig.FUN_MAGIC_GAIN, sprite.getChristmasMagic());
        assertTrue(performed);
    }

    @Test
    public void spriteGainsWhenWork() {
        Sprite sprite = newSprite();

        boolean performed = sprite.work();

        assertEquals(GameConfig.START_MAGIC + GameConfig.WORK_MAGIC_GAIN, sprite.getChristmasMagic());
        assertTrue(performed);
    }

    @Test
    public void spriteGainsWhenFantastic() {
        Sprite sprite = newSprite();

        boolean performed = sprite.beFantastic();

        assertEquals(GameConfig.START_MAGIC + GameConfig.FANTASTIC_MAGIC_GAIN, sprite.getChristmasMagic());
        assertTrue(performed);
    }

    // Test Gain Elf :
    @Test
    public void elfGainsWhenWork() {
        Elf elf = newElf();

        boolean performed = elf.work();

        assertEquals(GameConfig.START_MAGIC + GameConfig.WORK_MAGIC_GAIN, elf.getChristmasMagic());
        assertTrue(performed);
    }

    // Test Gain Fairy :
    @Test
    public void fairyGainsWhenWork() {
        Fairy fairy = newFairy();

        boolean performed = fairy.work();

        assertEquals(GameConfig.START_MAGIC + GameConfig.WORK_MAGIC_GAIN, fairy.getChristmasMagic());
        assertTrue(performed);

    }

    @Test
    public void fairyGainsWhenFantastic() {
        Fairy fairy = newFairy();

        boolean performed = fairy.beFantastic();

        assertEquals(GameConfig.START_MAGIC + GameConfig.FANTASTIC_MAGIC_GAIN, fairy.getChristmasMagic());
        assertTrue(performed);
    }

    // Test Gain Werewolf nerf
    @Test
    public void werewolfGainsWhenFantasticNerf() {
        Werewolf werewolf = newWerewolf();

        boolean performed = werewolf.beFantastic();

        assertEquals(GameConfig.START_MAGIC + GameConfig.WEREWOLF_MAGIC_GAIN, werewolf.getChristmasMagic());
        assertTrue(performed);
    }

    // Test Repos :
    @Test
    public void spriteGainsWhenRepos() {
        Sprite sprite = newSprite();

        sprite.rest();
        boolean performed = sprite.work();

        assertEquals(GameConfig.START_MAGIC, sprite.getChristmasMagic());
        assertFalse(performed);
    }

    //Test Horloge
    @Test
    public void turnFourIsDayOneHourZero() {
        GameClock clock = new GameClock();
        for (int i = 0; i < 4; i++) {
            clock.nextTurn();
        }

        assertEquals(1, clock.getDays());
        assertEquals(0, clock.getHours());
    }
  
    // Test Age Lycanthrope
    @Test
    public void werewolfBecomesAdultAt18() {
        Werewolf youngWolf = new Werewolf("Alan", Sex.MALE, 17);
        Werewolf adultWolf = new Werewolf("Alan", Sex.MALE, 18);

        assertEquals(AgeCategory.YOUNG, youngWolf.getAgeCategory());
        assertEquals(AgeCategory.ADULT, adultWolf.getAgeCategory());
    }

    @Test
    public void werewolfBecomesOldAt65() {
        Werewolf adultWolf = new Werewolf("Alan", Sex.MALE, 64);
        Werewolf oldWolf = new Werewolf("Alan", Sex.MALE, 65);

        assertEquals(AgeCategory.ADULT, adultWolf.getAgeCategory());
        assertEquals(AgeCategory.OLD, oldWolf.getAgeCategory());
    }

    @Test
    public void strongerWerewolfHasHigherLevel() {
        Werewolf weakerWolf = new Werewolf("Alan", Sex.MALE, 24, 30, 0.5);
        Werewolf strongerWolf = new Werewolf("Paul", Sex.MALE, 24, 60, 0.5);

        assertTrue(strongerWolf.getLevel() > weakerWolf.getLevel());
    }

    @Test
    public void newbornWerewolfStartsWithNewbornMagic() {
        Werewolf newborn = new Werewolf(Sex.MALE, Rank.GAMMA, 10);

        assertEquals(0, newborn.getAge());
        assertEquals(GameConfig.NEWBORN_MAGIC, newborn.getChristmasMagic());
    }

}