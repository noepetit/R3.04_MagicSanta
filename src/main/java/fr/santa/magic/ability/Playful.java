package fr.santa.magic.ability;

/**
 * Represents a character that can have fun.
 */
public interface Playful {
    /**
     * Makes the character have fun.
     *
     * @return true if the activity took place, false if the character is at rest
     */
    boolean haveFun();

}
