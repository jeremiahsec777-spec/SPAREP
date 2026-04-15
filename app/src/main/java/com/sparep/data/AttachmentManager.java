package com.sparep.data;

import java.util.UUID;

public class AttachmentManager {
    public static class Attachment {
        public String id;
        public String noteId;
        public String filePath;
        public String mimeType;
        public long createdAt;

        public Attachment(String id, String noteId, String filePath, String mimeType, long createdAt) {
            this.id = id;
            this.noteId = noteId;
            this.filePath = filePath;
            this.mimeType = mimeType;
            this.createdAt = createdAt;
        }
    }

    public Attachment createAttachment(String noteId, String originalPath, String mimeType) {
        String id = UUID.randomUUID().toString();
        // In a real Android app, we would copy the file to app's internal storage
        // Here we just simulate the metadata creation
        String internalPath = "attachments/" + id + "_" + getFileName(originalPath);
        return new Attachment(id, noteId, internalPath, mimeType, System.currentTimeMillis());
    }

    private String getFileName(String path) {
        int lastSlash = path.lastIndexOf('/');
        if (lastSlash == -1) return path;
        return path.substring(lastSlash + 1);
    }
}
