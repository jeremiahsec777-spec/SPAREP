package com.sparep.data;

import android.content.Context;
import com.sparep.srs.FSRSEngine;
import java.util.List;
import java.util.UUID;

public class NoteRepository {
    private DatabaseHelper dbHelper;
    private FSRSEngine srsEngine;

    public NoteRepository(Context context) {
        this.dbHelper = new DatabaseHelper(context);
        this.srsEngine = new FSRSEngine();
    }

    public List<Note> getAllNotes() {
        return dbHelper.getAllNotes();
    }

    public void insertNote(Note note) {
        if (note.id == null) {
            note.id = UUID.randomUUID().toString();
        }
        if (note.createdAt == 0) {
            note.createdAt = System.currentTimeMillis();
        }
        if (note.updatedAt == 0) {
            note.updatedAt = System.currentTimeMillis();
        }
        dbHelper.insertNote(note);
    }

    public void updateNoteRating(Note note, int rating) {
        FSRSEngine.CardState current = new FSRSEngine.CardState(
            note.difficulty,
            note.stability,
            note.interval,
            note.lapses,
            note.reviews,
            note.scheduledAt
        );

        FSRSEngine.CardState next = srsEngine.nextState(current, rating, System.currentTimeMillis());

        note.difficulty = next.difficulty;
        note.stability = next.stability;
        note.interval = next.interval;
        note.lapses = next.lapses;
        note.reviews = next.reviews;
        note.scheduledAt = next.scheduledAt;

        dbHelper.updateNote(note);
    }

    public void updateNote(Note note) {
        dbHelper.updateNote(note);
    }
}
