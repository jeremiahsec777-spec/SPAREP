package com.sparep.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "sparep.db";
    private static final int DATABASE_VERSION = 4;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE notes (" +
                "id TEXT PRIMARY KEY," +
                "title TEXT," +
                "content TEXT," +
                "category TEXT," +
                "cloze_deletion TEXT," +
                "difficulty REAL DEFAULT 0.0," +
                "stability REAL DEFAULT 0.0," +
                "interval INTEGER DEFAULT 0," +
                "lapses INTEGER DEFAULT 0," +
                "reviews INTEGER DEFAULT 0," +
                "scheduled_at INTEGER," +
                "created_at INTEGER NOT NULL," +
                "updated_at INTEGER NOT NULL" +
                ")");

        db.execSQL("CREATE VIRTUAL TABLE notes_fts USING fts5(id UNINDEXED, title, content, category)");

        db.execSQL("CREATE TABLE review_logs (" +
                "id TEXT PRIMARY KEY," +
                "note_id TEXT NOT NULL," +
                "rating INTEGER NOT NULL," +
                "scheduled_days INTEGER NOT NULL," +
                "elapsed_days INTEGER NOT NULL," +
                "review_at INTEGER NOT NULL," +
                "state INTEGER NOT NULL," +
                "FOREIGN KEY (note_id) REFERENCES notes(id) ON DELETE CASCADE" +
                ")");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS notes");
        db.execSQL("DROP TABLE IF EXISTS notes_fts");
        db.execSQL("DROP TABLE IF EXISTS review_logs");
        onCreate(db);
    }

    public void insertNote(Note note) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put("id", note.id);
            values.put("category", note.category);
            values.put("content", note.content);
            values.put("title", note.title);
            values.put("cloze_deletion", note.clozeDeletion);
            values.put("difficulty", note.difficulty);
            values.put("stability", note.stability);
            values.put("interval", note.interval);
            values.put("lapses", note.lapses);
            values.put("reviews", note.reviews);
            values.put("scheduled_at", note.scheduledAt);
            values.put("created_at", note.createdAt);
            values.put("updated_at", note.updatedAt);
            db.insert("notes", null, values);

            ContentValues ftsValues = new ContentValues();
            ftsValues.put("id", note.id);
            ftsValues.put("title", note.title);
            ftsValues.put("content", note.content);
            ftsValues.put("category", note.category);
            db.insert("notes_fts", null, ftsValues);

            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    public void updateNote(Note note) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("difficulty", note.difficulty);
        values.put("stability", note.stability);
        values.put("interval", note.interval);
        values.put("lapses", note.lapses);
        values.put("reviews", note.reviews);
        values.put("scheduled_at", note.scheduledAt);
        values.put("updated_at", System.currentTimeMillis());
        db.update("notes", values, "id = ?", new String[]{note.id});
    }

    public List<Note> getAllNotes() {
        List<Note> notes = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id, category, content, title, difficulty, stability, interval, lapses, reviews, scheduled_at, cloze_deletion FROM notes", null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                Note note = new Note();
                note.id = cursor.getString(0);
                note.category = cursor.getString(1);
                note.content = cursor.getString(2);
                note.title = cursor.getString(3);
                note.difficulty = cursor.getDouble(4);
                note.stability = cursor.getDouble(5);
                note.interval = cursor.getInt(6);
                note.lapses = cursor.getInt(7);
                note.reviews = cursor.getInt(8);
                note.scheduledAt = cursor.getLong(9);
                note.clozeDeletion = cursor.getString(10);
                notes.add(note);
            }
            cursor.close();
        }
        return notes;
    }
}
