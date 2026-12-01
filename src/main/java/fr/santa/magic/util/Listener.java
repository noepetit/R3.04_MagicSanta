package fr.santa.magic.util;
/**
 * Represents an observer who reacts to events of a given type.
 * @param <E> event type received.
 */
public interface Listener<E> {
    /**
     * Called when an event is published.
     * @param event event received
     */
    void onEvent(E event);
}
