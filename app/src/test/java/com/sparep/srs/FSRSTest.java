package com.sparep.srs;

import com.sparep.srs.FSRSEngine.CardState;

public class FSRSTest {
    public static void main(String[] args) {
        FSRSEngine engine = new FSRSEngine();
        long now = System.currentTimeMillis();

        // New card
        CardState initial = new CardState(0, 0, 0, 0, 0, 0);

        // First review: "Good" (rating 3)
        CardState s1 = engine.nextState(initial, 3, now);
        System.out.println("First review (Good):");
        System.out.println("Difficulty: " + s1.difficulty);
        System.out.println("Stability: " + s1.stability);
        System.out.println("Interval: " + s1.interval);

        if (s1.interval >= 1) {
            System.out.println("TEST PASSED: First interval set.");
        } else {
            System.out.println("TEST FAILED: Interval should be >= 1.");
        }

        // Second review: "Again" (rating 1)
        CardState s2 = engine.nextState(s1, 1, now + 86400000L);
        System.out.println("\nSecond review (Again):");
        System.out.println("Lapses: " + s2.lapses);

        if (s2.lapses == 1) {
            System.out.println("TEST PASSED: Lapses incremented.");
        } else {
            System.out.println("TEST FAILED: Lapses should be 1.");
        }
    }
}
