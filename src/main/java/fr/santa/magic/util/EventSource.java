package fr.santa.magic.util;

import java.util.ArrayList;
import java.util.List;

/**
 * A source of events that warns its subscribers
 * @param <E> event received.
 */
public class EventSource<E> {
    private final List<Listener<E>> subscriberList;
    /**
     * Creates a source without a subscriber
     */
    public EventSource() {
        this.subscriberList = new ArrayList<>();
    }
    /**
     * Add a subscriber if it is not already subscribed
     * @param listener subscriber received
     */
    public void subscribe(Listener<E> listener) {
        if (!subscriberList.contains(listener)) {
            subscriberList.add(listener);
        }
    }
    /**
     * Delete a subscriber
     * @param listener subscriber received
     */
    public void unsubscribe(Listener<E> listener) {
        subscriberList.remove(listener);
    }
    /**
     * Read a copy of subscriberList
     * Send at subscriber the event
     * @param event event received
     */
    public void publish(E event){
        List<Listener<E>> subscriberListCopy = List.copyOf(this.subscriberList);
        for (Listener<E> subscriber : subscriberListCopy) {
            subscriber.onEvent(event);
        }
    }
}
