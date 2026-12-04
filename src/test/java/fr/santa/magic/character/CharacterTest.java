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
import fr.santa.magic.util.Listener;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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

    // Test magic change :
    @Test
    public void increaseMagicPublishesPositiveChange(){
        Sprite sprite = newSprite();
        List<MagicChange> receivedEvents = new ArrayList<>();
        Listener<MagicChange> listener = new Listener<MagicChange>() {
            @Override
            public void onEvent(MagicChange event) {
                receivedEvents.add(event);
            }
        };
        sprite.getMagicEvents().subscribe(listener);
        sprite.increaseChristmasMagic(3);

        assertEquals(1, receivedEvents.size());
        assertEquals(3, receivedEvents.getFirst().delta());
        assertSame(sprite, receivedEvents.getFirst().source());
    }

    @Test
    public void decreaseMagicPublishesNegativeChange(){
        Sprite sprite = newSprite();
        List<MagicChange> receivedEvents = new ArrayList<>();
        Listener<MagicChange> listener = new Listener<MagicChange>() {
            @Override
            public void onEvent(MagicChange event) {
                receivedEvents.add(event);
            }
        };
        sprite.getMagicEvents().subscribe(listener);
        sprite.decreaseChristmasMagic(3);

        assertEquals(1, receivedEvents.size());
        assertEquals(-3, receivedEvents.getFirst().delta());
        assertSame(sprite, receivedEvents.getFirst().source());
    }

    @Test
    public void increaseMagicCapsDeltaAtMax(){
        Sprite sprite = newSprite();
        sprite.increaseChristmasMagic(GameConfig.MAX_STAT - (GameConfig.START_MAGIC + 2));
        int difference = GameConfig.MAX_STAT - sprite.getChristmasMagic();

        assertTrue(difference >= 1);

        List<MagicChange> receivedEvents = new ArrayList<>();
        Listener<MagicChange> listener = new Listener<MagicChange>() {
            @Override
            public void onEvent(MagicChange event) {
                receivedEvents.add(event);
            }
        };

        sprite.getMagicEvents().subscribe(listener);
        sprite.increaseChristmasMagic(difference + 10);

        assertEquals(1, receivedEvents.size());
        assertEquals(GameConfig.MAX_STAT, sprite.getChristmasMagic());
        assertEquals(difference, receivedEvents.getFirst().delta());
    }

    @Test
    public void increaseMagicAtMaxPublishesNothing() {
        Sprite sprite = newSprite();
        sprite.increaseChristmasMagic(GameConfig.MAX_STAT - GameConfig.START_MAGIC);

        assertEquals(GameConfig.MAX_STAT, sprite.getChristmasMagic());

        List<MagicChange> receivedEvents = new ArrayList<>();
        Listener<MagicChange> listener = new Listener<MagicChange>() {
            @Override
            public void onEvent(MagicChange event) {
                receivedEvents.add(event);
            }
        };
        sprite.getMagicEvents().subscribe(listener);
        sprite.increaseChristmasMagic(10);

        assertTrue(receivedEvents.isEmpty());
    }
}