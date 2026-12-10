package fr.santa.magic.character.werewolf;

import fr.santa.magic.character.Sex;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the howls and the reactions of werewolves.
 */
class HowlTest {

    @Test
    void belongingHowlGetsOneReplyWithoutALoop() {
        Colony colony = new Colony(new Random(42));
        Pack pack = new Pack();

        Werewolf alan = new Werewolf("Alan", Sex.MALE, 30);
        Werewolf lou = new Werewolf("Lou", Sex.FEMALE, 30);
        Werewolf leo = new Werewolf("Leo", Sex.MALE, 30);

        pack.add(List.of(alan, lou, leo));
        colony.register(alan);
        colony.register(lou);
        colony.register(leo);
        leo.rest();

        List<Howl> received = new ArrayList<>();
        colony.getHowls().subscribe(received::add);

        alan.howl(new BelongingHowl(alan, false));

        assertEquals(2, received.size());

        for (Howl howl : received) {
            if (howl.isResponse()) {
                assertSame(lou, howl.getEmitter());
            }
        }

        assertTrue(received.stream().anyMatch(Howl::isResponse));
    }
}