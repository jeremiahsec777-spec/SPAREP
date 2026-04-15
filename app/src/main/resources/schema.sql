-- SpaRep SQLite Schema

-- Core Notes table
CREATE TABLE notes (
    id TEXT PRIMARY KEY, -- UUID string
    title TEXT,
    content TEXT,
    category TEXT,
    cloze_deletion TEXT,
    difficulty REAL DEFAULT 0.0,
    stability REAL DEFAULT 0.0,
    interval INTEGER DEFAULT 0,
    lapses INTEGER DEFAULT 0,
    reviews INTEGER DEFAULT 0,
    scheduled_at INTEGER, -- Timestamp in milliseconds
    created_at INTEGER NOT NULL,
    updated_at INTEGER NOT NULL
);

-- FTS5 table for high-velocity search
CREATE VIRTUAL TABLE notes_fts USING fts5(
    id UNINDEXED,
    title,
    content,
    category
);

-- Review stats table for FSRS tracking
CREATE TABLE review_logs (
    id TEXT PRIMARY KEY, -- UUID string
    note_id TEXT NOT NULL,
    rating INTEGER NOT NULL, -- 1: Again, 2: Hard, 3: Good, 4: Easy
    scheduled_days INTEGER NOT NULL,
    elapsed_days INTEGER NOT NULL,
    review_at INTEGER NOT NULL,
    state INTEGER NOT NULL, -- 0: New, 1: Learning, 2: Review, 3: Relearning
    FOREIGN KEY (note_id) REFERENCES notes(id) ON DELETE CASCADE
);

-- Attachments table for images and media
CREATE TABLE attachments (
    id TEXT PRIMARY KEY, -- UUID string
    note_id TEXT NOT NULL,
    file_path TEXT NOT NULL, -- Relative path in scoped storage
    mime_type TEXT,
    created_at INTEGER NOT NULL,
    FOREIGN KEY (note_id) REFERENCES notes(id) ON DELETE CASCADE
);

-- Links table for Knowledge Graph (refractive filaments)
CREATE TABLE links (
    id TEXT PRIMARY KEY, -- UUID string
    source_note_id TEXT NOT NULL,
    target_note_id TEXT NOT NULL,
    link_type TEXT DEFAULT 'WikiLink',
    created_at INTEGER NOT NULL,
    FOREIGN KEY (source_note_id) REFERENCES notes(id) ON DELETE CASCADE,
    FOREIGN KEY (target_note_id) REFERENCES notes(id) ON DELETE CASCADE
);

-- Index for scheduled reviews
CREATE INDEX idx_notes_scheduled_at ON notes(scheduled_at);
