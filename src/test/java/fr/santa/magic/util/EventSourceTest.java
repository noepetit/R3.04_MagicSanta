package fr.santa.magic.util;

import fr.santa.magic.character.MagicChange;
import fr.santa.magic.character.Sex;
import fr.santa.magic.character.humanoid.Sprite;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the subscription and publication of events.
 */
public class EventSourceTest {

    private Sprite newSprite() {
        return new Sprite("Jerry", Sex.MALE, 20);
    }

    @Test
    public void subscriberReceivesPublishedEvent(){
        EventSource<MagicChange> eventSource = new EventSource<>(); // source
        Sprite sprite = newSprite(); // Character concerned by event
        MagicChange magicChange = new MagicChange(sprite, 3 ); // event
        List<MagicChange> receivedEvents = new ArrayList<>();
        Listener<MagicChange> listener = new Listener<MagicChange>() {
            @Override
            public void onEvent(MagicChange event) {
                receivedEvents.add(event);
            }
        };
        eventSource.subscribe(listener);
        eventSource.publish(magicChange);

        assertEquals(1, receivedEvents.size());
        assertEquals(magicChange, receivedEvents.getFirst());

    }

    @Test
    public void unsubscribedListenerDoesNotReceiveEvent(){
        EventSource<MagicChange> eventSource = new EventSource<>(); // source
        Sprite sprite = newSprite(); // Character concerned by event
        MagicChange magicChange = new MagicChange(sprite, 3 ); // event
        List<MagicChange> receivedEvents = new ArrayList<>();
        Listener<MagicChange> listener = new Listener<MagicChange>() {
            @Override
            public void onEvent(MagicChange event) {
                receivedEvents.add(event);
            }
        };
        eventSource.subscribe(listener);
        eventSource.unsubscribe(listener);
        eventSource.publish(magicChange);

        assertTrue(receivedEvents.isEmpty());
    }

    @Test
    public void duplicateSubscriptionReceivesEventOnce(){
        EventSource<MagicChange> eventSource = new EventSource<>(); // source
        Sprite sprite = newSprite(); // Character concerned by event
        MagicChange magicChange = new MagicChange(sprite, 3 ); // event
        List<MagicChange> receivedEvents = new ArrayList<>();
        Listener<MagicChange> listener = new Listener<MagicChange>() {
            @Override
            public void onEvent(MagicChange event) {
                receivedEvents.add(event);
            }
        };
        eventSource.subscribe(listener);
        eventSource.subscribe(listener);
        eventSource.publish(magicChange);

        assertEquals(1, receivedEvents.size());
        assertEquals(magicChange, receivedEvents.getFirst());
    }

    @Test
    public void listenerCanUnsubscribeDuringPublish(){
        EventSource<MagicChange> eventSource = new EventSource<>(); // source
        Sprite sprite = newSprite(); // Character concerned by event
        MagicChange magicChange = new MagicChange(sprite, 3 ); // event
        List<MagicChange> receivedEvents = new ArrayList<>();
        Listener<MagicChange> listener = new Listener<MagicChange>() {
            @Override
            public void onEvent(MagicChange event) {
                receivedEvents.add(event);
                eventSource.unsubscribe(this);
            }
        };
        eventSource.subscribe(listener);
        assertDoesNotThrow(()-> {
            eventSource.publish(magicChange);
        });
        eventSource.publish(magicChange);
        assertEquals(1, receivedEvents.size());
        assertEquals(magicChange, receivedEvents.getFirst());
    }
}
