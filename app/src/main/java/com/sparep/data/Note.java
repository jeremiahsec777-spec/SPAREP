package com.sparep.data;

public class Note {
    public String id;
    public String title;
    public String content;
    public String category;
    public String clozeDeletion;
    public double difficulty;
    public double stability;
    public int interval;
    public int lapses;
    public int reviews;
    public long scheduledAt;
    public long createdAt;
    public long updatedAt;

    public Note() {}

    public Note(String category, String content, String title) {
        this.category = category;
        this.content = content;
        this.title = title;
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
    }
}
