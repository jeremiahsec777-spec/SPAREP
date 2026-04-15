package com.sparep.srs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class BurnoutGuard {
    private int maxDailyReviews;

    public BurnoutGuard(int maxDailyReviews) {
        this.maxDailyReviews = maxDailyReviews;
    }

    public static class Note {
        public String id;
        public long scheduledAt;
        public double difficulty;
        public int interval;

        public Note(String id, long scheduledAt, double difficulty, int interval) {
            this.id = id;
            this.scheduledAt = scheduledAt;
            this.difficulty = difficulty;
            this.interval = interval;
        }
    }

    public List<Note> balanceLoad(List<Note> upcomingNotes, long targetDayStart) {
        long dayInMillis = 86400000L;
        long targetDayEnd = targetDayStart + dayInMillis;

        List<Note> targetDayNotes = new ArrayList<>();
        List<Note> otherNotes = new ArrayList<>();

        for (Note note : upcomingNotes) {
            if (note.scheduledAt >= targetDayStart && note.scheduledAt < targetDayEnd) {
                targetDayNotes.add(note);
            } else {
                otherNotes.add(note);
            }
        }

        if (targetDayNotes.size() <= maxDailyReviews) {
            return upcomingNotes;
        }

        // Sort by difficulty (desc) and interval (asc) to keep easy/mature cards for later if needed
        Collections.sort(targetDayNotes, new Comparator<Note>() {
            @Override
            public int compare(Note n1, Note n2) {
                if (n1.difficulty != n2.difficulty) {
                    return Double.compare(n2.difficulty, n1.difficulty);
                }
                return Integer.compare(n1.interval, n2.interval);
            }
        });

        List<Note> balancedNotes = new ArrayList<>();
        for (int i = 0; i < targetDayNotes.size(); i++) {
            Note note = targetDayNotes.get(i);
            if (i >= maxDailyReviews) {
                // Postpone to next day
                note.scheduledAt += dayInMillis;
            }
            balancedNotes.add(note);
        }
        balancedNotes.addAll(otherNotes);

        return balancedNotes;
    }
}
