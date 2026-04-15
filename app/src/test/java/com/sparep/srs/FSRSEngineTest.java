package com.sparep.srs;

import static org.junit.Assert.*;
import org.junit.Test;
import com.sparep.srs.FSRSEngine.CardState;

public class FSRSEngineTest {
    @Test
    public void testInitialState() {
        FSRSEngine engine = new FSRSEngine();
        long now = System.currentTimeMillis();
        CardState initial = new CardState(0, 0, 0, 0, 0, 0);

        CardState next = engine.nextState(initial, 3, now);

        assertTrue("Interval should be >= 1", next.interval >= 1);
        assertEquals("Reviews should be 1", 1, next.reviews);
        assertTrue("Difficulty should be initialized", next.difficulty > 0);
        assertTrue("Stability should be initialized", next.stability > 0);
    }

    @Test
    public void testAgainRating() {
        FSRSEngine engine = new FSRSEngine();
        long now = System.currentTimeMillis();
        CardState initial = new CardState(0, 0, 0, 0, 0, 0);
        CardState s1 = engine.nextState(initial, 3, now);

        CardState s2 = engine.nextState(s1, 1, now + 86400000L);

        assertEquals("Lapses should be 1", 1, s2.lapses);
    }
}
