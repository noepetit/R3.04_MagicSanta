package fr.santa.magic.village;

import fr.santa.magic.building.*;
import fr.santa.magic.character.Character;
import fr.santa.magic.character.Creature;
import fr.santa.magic.character.Humanoid;
import fr.santa.magic.character.creature.Snowman;
import fr.santa.magic.character.humanoid.Prank;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.character.werewolf.Colony;
import fr.santa.magic.character.werewolf.Werewolf;
import fr.santa.magic.character.CharacterFactory;
import fr.santa.magic.character.werewolf.Pack;
import fr.santa.magic.config.GameConfig;
import fr.santa.magic.exception.AccessDeniedException;
import fr.santa.magic.exception.BuildingFullException;
import fr.santa.magic.exception.VillageException;
import fr.santa.magic.exception.VillageLimitException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * Holds every building of the village and is the only place that places, moves or removes a character.
 */
public class Village {

    private final int maxArea;
    private final int maxCapacity;
    private final List<Building> buildings;
    private final Colony colony;
    private final GameClock clock;
    private final ClockTower clockTower;
    private final List<Character> toRemove = new ArrayList<>();

    /**
     * Creates an empty village.
     *
     * @param maxArea maximum total area allowed for all buildings
     * @param maxCapacity maximum total capacity allowed for all buildings
     * @param colony werewolf colony of the village
     * @param clock clock shared by the village
     * @param clockTower tower that tracks the total magic
     */
    public Village(int maxArea, int maxCapacity, Colony colony, GameClock clock, ClockTower clockTower) {
        this.maxArea = maxArea;
        this.maxCapacity = maxCapacity;
        this.buildings = new ArrayList<>();
        this.colony = colony;
        this.clock = clock;
        this.clockTower = clockTower;
    }

    /**
     * Adds a building, refusing it if it would exceed the village's limits or duplicate a unique building.
     * @param b building to add
     * @throws VillageLimitException if the area/capacity limit or the uniqueness rule is broken
     */
    public void addBuilding(Building b) throws VillageLimitException {
        if (totalArea() + b.getArea() > maxArea || totalCapacity() + b.getCapacity() > maxCapacity) {
            throw new VillageLimitException("Le village a atteint sa limite de superficie ou de capacité");
        }
        if (b instanceof SantaHouse && hasBuildingOfType(SantaHouse.class)) {
            throw new VillageLimitException("Le village a déjà une maison du Père Noël");
        }
        if (b instanceof ClockTower && hasBuildingOfType(ClockTower.class)) {
            throw new VillageLimitException("Le village a déjà une tour de l'horloge");
        }

        buildings.add(b);
    }

    /**
     * Returns the total area of the buildings.
     *
     * @return the total area
     */
    private int totalArea() {
        int total = 0;
        for (Building b : buildings) {
            total += b.getArea();
        }
        return total;
    }

    /**
     * Returns the total capacity of the buildings.
     *
     * @return the total capacity
     */
    private int totalCapacity() {
        int total = 0;
        for (Building b : buildings) {
            total += b.getCapacity();
        }
        return total;
    }

    /**
     * Checks whether the village has a building of the given type.
     *
     * @param type the building class
     * @return true if such a building exists, false otherwise
     */
    private boolean hasBuildingOfType(Class<?> type) {
        for (Building b : buildings) {
            if (type.isInstance(b)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Places a character in a building, tracks its magic and, if it is a werewolf, registers it in the colony.
     * @param c character to place
     * @param b building to place it in
     * @throws BuildingFullException if the building is full
     * @throws AccessDeniedException if the character is not allowed in
     */
    public void register(Character c, Building b) throws BuildingFullException, AccessDeniedException {
        b.welcome(c);
        clockTower.track(c);

        if (c instanceof Werewolf wolf) {
            colony.register(wolf);
        }
    }

    /**
     * Checks each pack for newborns and registers them in its enclosure.
     *
     * @param factory the factory used to create the newborns
     * @throws BuildingFullException if the enclosure is full during registration
     * @throws AccessDeniedException if a newborn cannot enter the enclosure
     */
    public void reproduceWerewolves(CharacterFactory factory)
            throws BuildingFullException, AccessDeniedException {
        for (Building building : buildings) {
            if (building instanceof Enclosure enclosure && enclosure.getPack() != null) {
                Pack pack = enclosure.getPack();
                int freePlaces = enclosure.getCapacity() - enclosure.getOccupantCount();

                for (Werewolf newborn : pack.launchReproduction(factory, clock, freePlaces)) {
                    register(newborn, enclosure);
                }
            }
        }
    }

    /**
     * Removes a character from its building and every registry (tower, colony, pack).
     * @param c character to remove
     */
    public void unregister(Character c) {
        Building building = findBuildingOf(c);
        if (building != null) {
            building.release(c);
        }

        clockTower.untrack(c);

        if (c instanceof Werewolf wolf) {
            colony.unregister(wolf);
        }
    }

    /**
     * Moves a character from one building to another. If the arrival fails, the character stays where it was.
     * @param c character to move
     * @param from building it currently occupies
     * @param to building it tries to enter
     * @throws VillageException if the move is refused
     */
    public void move(Character c, Building from, Building to) throws VillageException {
        if (c instanceof Werewolf wolf) {
            colony.checkTransfer(wolf);
        }

        if (hasNightPass(c)) {
            to.forceWelcome(c);
        } else {
            to.welcome(c);
        }

        from.release(c);
    }

    /**
     * Checks whether a character may ignore the entry rules: a lone werewolf of high enough level, at night.
     *
     * @param c the character
     * @return true if it has the night pass, false otherwise
     */
    private boolean hasNightPass(Character c) {
        return clock.isNight()
                && c instanceof Werewolf wolf
                && wolf.isLone()
                && wolf.getLevel() >= GameConfig.NIGHT_PASS_MIN_LEVEL;
    }

    /**
     * Finds the building of a character.
     *
     * @param c character to locate
     * @return the building that currently holds the character, or null if none does
     */
    public Building findBuildingOf(Character c) {
        for (Building b : buildings) {
            if (b.getOccupants().contains(c)) {
                return b;
            }
        }
        return null;
    }

    /**
     * Returns the number of characters in the village.
     *
     * @return total number of characters currently in the village
     */
    public int getCharacterCount() {
        int count = 0;
        for (Building b : buildings) {
            count += b.getOccupantCount();
        }
        return count;
    }

    /**
     * Describes every character of the village.
     *
     * @return every character in the village, one per line, with their building
     */
    public String displayAllCharacters() {
        StringBuilder result = new StringBuilder();
        for (Building b : buildings) {
            for (Character c : b.getOccupants()) {
                result.append(c.getName()).append(" (").append(b.getClass().getSimpleName()).append(")").append(System.lineSeparator());
            }
        }
        return result.toString();
    }

    /**
     * Returns the total Christmas magic of the village.
     *
     * @return total Christmas magic of the village, read from the clock tower
     */
    public int getTotalMagic() {
        return clockTower.getTotalMagic();
    }

    /**
     * Returns the buildings of the village.
     *
     * @return every building of the village
     */
    public List<Building> getBuildings() {
        return List.copyOf(buildings);
    }

    /**
     * Returns the characters of the village.
     *
     * @return every character currently in the village
     */
    public List<Character> getAllCharacters() {
        List<Character> all = new ArrayList<>();
        for (Building b : buildings) {
            all.addAll(b.getOccupants());
        }
        return all;
    }

    /**
     * Checks for deadly encounters and clears the sound flags for the next turn.
     *
     * @param random the shared random generator
     */
    public void checkDeadlyEncounters(Random random) {
        for (Building building : buildings) {
            List<Character> occupants = building.getOccupants();
            boolean hasCreature = false;
            boolean hasWerewolf = false;

            for (Character occupant : occupants) {
                if (toRemove.contains(occupant)) {
                    continue;
                }

                if (occupant instanceof Creature) {
                    hasCreature = true;
                }

                if (occupant instanceof Werewolf) {
                    hasWerewolf = true;
                }
            }

            if (hasCreature) {
                checkVictims(occupants, hasWerewolf, random);
            }

            for (Character occupant : occupants) {
                occupant.resetSound();
            }
        }
    }

    /**
     * Makes each humanoid of a building risk being devoured; the humanoid witnesses lose magic.
     *
     * @param occupants the occupants of the building
     * @param hasWerewolf true if a werewolf is in the building
     * @param random the shared random generator
     */
    private void checkVictims(List<Character> occupants, boolean hasWerewolf, Random random) {
        for (Character occupant : occupants) {
            if (!(occupant instanceof Humanoid) || toRemove.contains(occupant)) {
                continue;
            }
            int chance = getDevourChance(occupant, hasWerewolf);

            if (random.nextInt(100) < chance) {
                markDead(occupant);
                for (Character witness : occupants) {
                    if (witness instanceof Humanoid && !toRemove.contains(witness)) {
                        witness.decreaseChristmasMagic(GameConfig.WITNESS_MAGIC_LOSS);
                    }
                }
            }
        }
    }

    /**
     * Returns the chance that a humanoid is devoured, depending on its state and on the presence of a werewolf.
     *
     * @param character the humanoid at risk
     * @param hasWerewolf true if a werewolf is in the building
     * @return the chance, out of 100
     */
    private int getDevourChance(Character character, boolean hasWerewolf) {
        int chance = GameConfig.DEVOUR_CHANCE_OTHER;

        if (!character.isActive()) {
            chance = GameConfig.DEVOUR_CHANCE_RESTING;
        } else if (character.hasMadeSoundThisTurn()) {
            chance = GameConfig.DEVOUR_CHANCE_NOISY;
        }
        if (hasWerewolf) {
            chance += GameConfig.WEREWOLF_DEVOUR_BONUS;
        }

        return chance;
    }

    /**
     * Marks a character as dead; it is removed from the village at the next call to removeDeadCharacters().
     * @param c dead character
     */
    public void markDead(Character c) {
        toRemove.add(c);
    }

    /**
     * Removes every marked-dead character and unregisters it from the tower, the colony and its pack.
     * Walks each building's occupants with an explicit Iterator so several deaths in the same building
     * can be removed in the same pass without a ConcurrentModificationException.
     */
    public void removeDeadCharacters() {
        for (Building b : buildings) {
            Iterator<Character> it = b.occupantIterator();
            while (it.hasNext()) {
                Character c = it.next();
                if (toRemove.contains(c)) {
                    it.remove();
                    clockTower.untrack(c);
                    if (c instanceof Werewolf wolf) {
                        colony.unregister(wolf);
                    }
                }
            }
        }
        toRemove.clear();
    }

    /**
     * Checks whether a building is a rest place for the given character.
     * @param building building to check
     * @param character character who needs rest
     * @return true if humanoid in a dormitory or creature in an enclosure, false otherwise
     */
    private boolean isRestBuildingFor(Building building, Character character) {
        return (character instanceof Humanoid && building instanceof Dormitory) || (character instanceof Creature && building instanceof Enclosure);
    }

    /**
     * Moves a character to the first rest building that accepts it.
     * @param character character to send to rest
     * @return true if the character was moved, false if no rest building had room
     */
    public boolean sendToRest(Character character) {
        Building currentBuilding = findBuildingOf(character);
        if (currentBuilding == null) {
            return false;
        }
        if (isRestBuildingFor(currentBuilding, character)) {
            return true;
        }
        for (Building building : buildings) {
            if (!isRestBuildingFor(building, character) || building == currentBuilding) {
                continue;
            }
            try {
                move(character, currentBuilding, building);
                return true;
            } catch (VillageException _) {
                // full or refused: try the next rest building.
            }
        }
        return false;
    }

    /**
     * Ends the turn of a character and sends it to a rest building if it is at rest. A snowman also counts its turns indoors and is marked dead once melted.
     * @param character character whose turn ends
     */
    public void endOfTurn(Character character) {
        Building currentBuilding = findBuildingOf(character);
        if (currentBuilding == null) {
            return;
        }
        if (character instanceof Snowman snowman) {
            if (currentBuilding.isClosed()) {
                snowman.spendTurnIndoors();
            } else {
                snowman.spendTurnOutdoors();
            }
            if (snowman.isMelted()) {
                markDead(snowman);
                return;
            }
        }
        character.endOfTurn(isRestBuildingFor(currentBuilding, character));
        if (!character.isActive()) {
            sendToRest(character);
        }
    }

    /**
     * Makes a sprite play a prank on the occupants of its building.
     * @param prank prank to play
     * @param sprite sprite playing the prank
     */
    public void playPrank(Prank prank, Sprite sprite) {
        Building currentBuilding = findBuildingOf(sprite);
        if (currentBuilding == null) {
            return;
        }
        sprite.playPrank(prank, currentBuilding.getOccupants(), currentBuilding.isWorkplace());
    }
}