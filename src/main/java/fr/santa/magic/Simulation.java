package fr.santa.magic;

import fr.santa.magic.building.Building;
import fr.santa.magic.building.Enclosure;
import fr.santa.magic.building.Maintainable;
import fr.santa.magic.building.Storehouse;
import fr.santa.magic.character.Character;
import fr.santa.magic.character.CharacterFactory;
import fr.santa.magic.character.humanoid.Prank;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.character.werewolf.BelongingHowl;
import fr.santa.magic.character.werewolf.Colony;
import fr.santa.magic.character.werewolf.Pack;
import fr.santa.magic.character.werewolf.Werewolf;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.exception.VillageException;
import fr.santa.magic.food.FoodKind;
import fr.santa.magic.ui.Menu;
import fr.santa.magic.village.GameClock;
import fr.santa.magic.village.Santa;
import fr.santa.magic.village.Village;
import fr.santa.magic.village.GameOutcome;
import fr.santa.magic.village.GameStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Plays the village turn by turn: every step of a turn is its own short method.
 */
public class Simulation {
    private final Village village;
    private final Colony colony;
    private final GameClock clock;
    private final Santa santa;
    private final Menu menu;
    private final Random random;
    private final CharacterFactory factory;
    private GameOutcome outcome;
    private final List<Character> diedOfOldAge = new ArrayList<>();

    public Simulation(Village village, Colony colony, GameClock clock, Santa santa, Menu menu, Random random) {
        this.village = village;
        this.colony = colony;
        this.clock = clock;
        this.santa = santa;
        this.menu = menu;
        this.random = random;
        this.factory = new CharacterFactory(random);
    }

    /**
     * Plays one full turn.
     * @return true if the game should continue, false if it is won or lost
     */
    public boolean playTurn() {
        if (outcome == null) {
            outcome = new GameOutcome(village.getTotalMagic());
        }
        diedOfOldAge.clear();
        ageEveryone();
        randomizeStates();
        dirtyAndRestock();
        makeSounds();
        playPranks();
        moveSomeCharacters();
        runActivities();
        endTurnForCharacters();
        handleFuneralEncounters();
        updateColony();
        removeDead();
        santaTurn();
        boolean gameOver = checkEndOfGame();
        clock.nextTurn();
        return !gameOver;
    }

    private void randomizeStates() {
        for (Character c : village.getAllCharacters()) {
            if (random.nextInt(100) < GameConfig.RANDOM_EVENT_CHANCE) {
                c.increaseOrDecreaseFoodBar(randomSwing());
            }
            if (random.nextInt(100) < GameConfig.RANDOM_EVENT_CHANCE) {
                c.increaseOrDecreaseFatigue(randomSwing());
            }
        }
    }

    private int randomSwing() {
        return random.nextInt(2 * GameConfig.STATE_CHANGE_AMPLITUDE + 1) - GameConfig.STATE_CHANGE_AMPLITUDE;
    }

    private void dirtyAndRestock() {
        for (Building b : village.getBuildings()) {
            if (b instanceof Maintainable m && random.nextInt(100) < m.getDirtChance()) {
                m.getDirtier();
            }
            if (b instanceof Storehouse storehouse && random.nextInt(100) < GameConfig.RANDOM_EVENT_CHANCE) {
                FoodKind kind = FoodKind.values()[random.nextInt(FoodKind.values().length)];
                storehouse.store(kind, GameConfig.RESTOCK_QUANTITY);
            }
        }
    }

    private void makeSounds() {
        for (Character c : village.getAllCharacters()) {
            if (random.nextInt(100) < GameConfig.RANDOM_EVENT_CHANCE) {
                c.makeSound();
            }
        }
    }

    private void moveSomeCharacters() {
        List<Building> buildings = village.getBuildings();
        if (buildings.size() < 2) {
            return;
        }
        for (Character c : village.getAllCharacters()) {
            if (random.nextInt(100) >= GameConfig.RANDOM_EVENT_CHANCE) {
                continue;
            }
            Building from = village.findBuildingOf(c);
            Building to = buildings.get(random.nextInt(buildings.size()));
            if (from == null || from == to) {
                continue;
            }
            try {
                village.move(c, from, to);
            } catch (VillageException e) {
                //Le personnage reste sur place
            }
        }
    }

    private void runActivities() {
        for (Building b : village.getBuildings()) {
            b.performActivities();
        }
    }

    private void endTurnForCharacters() {
        for (Character c : village.getAllCharacters()) {
            village.endOfTurn(c);
        }
    }

    private void handleFuneralEncounters(){
        village.checkDeadlyEncounters(random);
    }

    private void attemptDominations(Pack pack) {
        List<Werewolf> members = pack.getMembers();
        for (Werewolf attacker : members) {
            if (random.nextInt(100) < GameConfig.RANDOM_EVENT_CHANCE) {
                Werewolf target = members.get(random.nextInt(members.size()));
                attacker.tryToDominate(target);
            }
        }
    }

    private void playPranks() {
        for (Character c : village.getAllCharacters()) {
            if (c instanceof Sprite sprite) {
                sprite.nextTurn(random);
                if (sprite.isPrankster()) {
                    Prank prank = Prank.values()[random.nextInt(Prank.values().length)];
                    village.playPrank(prank, sprite);
                }
            }
        }
    }

    private void howlRandomly(Pack pack) {
        for (Werewolf wolf : pack.getMembers()) {
            if (random.nextInt(100) < GameConfig.RANDOM_EVENT_CHANCE) {
                wolf.howl(new BelongingHowl(wolf, false));
            }
        }
    }

    private void updateColony() {
        List<Enclosure> enclosures = new ArrayList<>();
        for (Building b : village.getBuildings()) {
            if (b instanceof Enclosure enclosure) {
                enclosures.add(enclosure);
            }
        }

        colony.updatePacks(enclosures, clock.getTurn());

        for (Pack pack : colony.getPacks()) {
            pack.decreaseRankNaturally();
            attemptDominations(pack);
            howlRandomly(pack);
        }

        try {
            village.reproduceWerewolves(factory);
        } catch (VillageException e) {
            // enclos plein : pas de naissance ce tour
        }

        for (Werewolf transformed : colony.updateWerewolves()) {
            village.markDead(transformed);
        }
    }

    private void removeDead() {
        village.removeDeadCharacters();
    }

    private void santaTurn() {
        santa.resetActions();
        System.out.println();
        System.out.println("=== " + clock + " | Magie : " + village.getTotalMagic()
                + " (victoire à " + outcome.getWinThreshold()
                + ", défaite à " + outcome.getLoseThreshold() + ") ===");
        menu.playTurn();
    }

    /**
     * Past OLD_AGE, a character has (age - OLD_AGE) x OLD_AGE_DEATH_STEP % chance to die each year.
     */
    private boolean diesOfOldAge(Character c) {
        int yearsPastOldAge = c.getAge() - GameConfig.OLD_AGE;
        return yearsPastOldAge > 0 && random.nextInt(100) < yearsPastOldAge * GameConfig.OLD_AGE_DEATH_STEP;
    }

    /**
     * Returns the characters who died of old age during the last turn.
     *
     * @return the characters who died of old age
     */
    public List<Character> getDiedOfOldAge() {
        return new ArrayList<>(diedOfOldAge);
    }

    private void ageEveryone() {
        if (!clock.isNewYear()) {
            return;
        }
        for (Character c : village.getAllCharacters()) {
            c.growOld();
            if (diesOfOldAge(c)) {
                village.markDead(c);
                diedOfOldAge.add(c);
            }
        }
    }

    private boolean checkEndOfGame() {
        GameStatus status = outcome.evaluate(village.getTotalMagic(), clock.getTurn());
        if (status != GameStatus.RUNNING) {
            System.out.println(outcome.message(status));
            return true;
        }
        return false;
    }
}
