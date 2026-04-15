package com.sparep.srs;

import com.sparep.srs.BurnoutGuard.Note;
import java.util.ArrayList;
import java.util.List;

public class BurnoutGuardTest {
    public static void main(String[] args) {
        BurnoutGuard guard = new BurnoutGuard(2); // Max 2 reviews per day
        long today = 1000000L;

        List<Note> notes = new ArrayList<>();
        notes.add(new Note("1", today + 100, 5.0, 1));
        notes.add(new Note("2", today + 200, 6.0, 1));
        notes.add(new Note("3", today + 300, 7.0, 1)); // This should be postponed

        List<Note> balanced = guard.balanceLoad(notes, today);

        int todayCount = 0;
        int nextDayCount = 0;
        for (Note n : balanced) {
            if (n.scheduledAt >= today && n.scheduledAt < today + 86400000L) {
                todayCount++;
            } else if (n.scheduledAt >= today + 86400000L) {
                nextDayCount++;
            }
        }

        System.out.println("Today count: " + todayCount);
        System.out.println("Next day count: " + nextDayCount);

        if (todayCount == 2 && nextDayCount == 1) {
            System.out.println("TEST PASSED: Load balanced.");
        } else {
            System.out.println("TEST FAILED: Load balancing incorrect.");
        }
    }
}
