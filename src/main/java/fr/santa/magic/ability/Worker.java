package fr.santa.magic.ability;

/**
 * Represents a character that can work.
 */
public interface Worker {
    /**
     * Makes the character work.
     *
     * @return true if the activity took place, false if the character is at rest
     */
    boolean work();
}
