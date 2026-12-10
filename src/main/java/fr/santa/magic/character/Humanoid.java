package fr.santa.magic.character;

/**
 * Represents a humanoid of the village, such as an elf or a visitor.
 */
public abstract non-sealed class Humanoid extends Character {
    /**
     * Creates a humanoid.
     *
     * @param name the name of the humanoid
     * @param sex the sex of the humanoid
     * @param age the age of the humanoid
     */
    public Humanoid(String name, Sex sex, int age) {
        super(name, sex, age);
    }
}
