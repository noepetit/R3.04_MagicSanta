package fr.santa.magic.character;

import fr.santa.magic.character.creature.Reindeer;
import fr.santa.magic.character.Character;
import fr.santa.magic.character.creature.Snowman;
import fr.santa.magic.character.creature.Spirit;
import fr.santa.magic.character.humanoid.Elf;
import fr.santa.magic.character.humanoid.Fairy;
import fr.santa.magic.character.humanoid.Sprite;
import fr.santa.magic.character.humanoid.Visitor;
import fr.santa.magic.character.werewolf.Rank;
import fr.santa.magic.character.werewolf.Werewolf;
import fr.santa.magic.config.GameConfig;

import java.util.Random;
import java.util.ArrayList;
import java.util.List;

/**
 * Creates every character of the village with the shared {@code Random}.
 */
public class CharacterFactory {
    private final Random random;
    private int nameCounter = 0;

    /**
     * Creates a factory that draws all its random values from the given generator.
     *
     * @param random the shared random generator
     */
    public CharacterFactory(Random random) {
        this.random = random;
    }

    /**
     * Returns a new unique name for a character of the given kind.
     *
     * @param kind the kind of the character
     * @return the generated name
     */
    private String nextName(CharacterKind kind) {
        nameCounter++;
        return kind.name() + "-" + nameCounter;
    }

    /**
     * Creates a character of the given kind with a random sex and age.
     *
     * @param kind the kind of character to create
     * @return the new character
     */
    public Character create(CharacterKind kind) {
        String name = nextName(kind);
        int sexIndex = random.nextInt(Sex.values().length);
        Sex sex = Sex.values()[sexIndex];
        int age = random.nextInt(GameConfig.MAX_START_AGE + 1);
        return switch (kind) {
            case SPRITE -> new Sprite(name, sex, age);
            case ELF -> new Elf(name, sex, age);
            case FAIRY -> new Fairy(name, sex, age);
            case VISITOR -> new Visitor(name, sex, age);
            case REINDEER -> new Reindeer(name, sex, age);
            case SNOWMAN -> new Snowman(name, sex, age);
            case SPIRIT -> new Spirit(name, sex, age);
            case WEREWOLF -> new Werewolf(name, sex, age);
        };
    }

    /**
     * Creates a character of a random kind.
     *
     * @return the new character
     */
    public Character createRandom() {
        CharacterKind[] kinds = CharacterKind.values();
        int index = random.nextInt(kinds.length);
        return create(kinds[index]);
    }

    /**
     * Creates a newborn werewolf, aged 0 and with {@code NEWBORN_MAGIC} magic.
     *
     * @param sex the sex of the newborn
     * @param rank the rank given to the newborn
     * @return the new werewolf
     */
    public Werewolf createNewborn(Sex sex, Rank rank) {
        int strength = random.nextInt(GameConfig.MAX_STRENGTH - GameConfig.MIN_STRENGTH + 1) + GameConfig.MIN_STRENGTH;
        return new Werewolf(nextName(CharacterKind.WEREWOLF), sex, rank, strength);
    }

    /**
     * Creates a litter of newborn werewolves.
     *
     * @param rank the rank given to the newborns
     * @return the newborn werewolves
     */
    public List<Werewolf> createLitter(Rank rank) {
        int size = random.nextInt(GameConfig.MIN_LITTER, GameConfig.MAX_LITTER + 1);
        List<Werewolf> newborns = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            Sex sex = random.nextBoolean() ? Sex.MALE : Sex.FEMALE;
            newborns.add(createNewborn(sex, rank));
        }

        return newborns;
    }
}
