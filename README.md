🫧 SpaRep: The Liquid Glass Learning Engine
SpaRep is an offline-first, high-velocity spaced repetition system (SRS) that hijacks the dopamine loops of social media and redirects them toward personal knowledge. Designed with a Liquid Glass aesthetic, it turns "study sessions" into a seamless, vertical "Reel" of your own insights.

🚀 Core Philosophy
Traditional SRS apps feel like work. SpaRep feels like browsing.

Zero Creation Tax: Ingest knowledge directly from other apps via Android System Intents.

Spatial UI: Notes aren't flat cards; they are glass physical objects floating in a refractive environment.

Strictly Offline: No cloud, no tracking, no AI. Your brain, your storage, your privacy.

✨ Features
🎞️ The "Learning Reel"
Vertical Pager: Full-screen immersive cards with 120Hz smooth scrolling.

Gesture-First Rating: Swipe Right (Easy), Left (Hard), or Long-Press to melt the liquid glass blur and reveal answers.

Dynamic Auras: Background mesh gradients shift colors based on the category of the note (e.g., #Dev is Electric Blue, #Quotes is Warm Sunset).

📥 Frictionless Ingestion
Smart Share Intent: Highlight text or images in Chrome, PDF readers, or notes apps and share directly to SpaRep.

Dual-Mode Saving: * Silent Save: Automatically files notes to a predicted category.

Quick-Sort Overlay: A Liquid Glass bottom-sheet allows for 1-tap category assignment.

Cloze Deletion: Automatic "Fill in the blank" generation using bracket syntax [[like this]].

🌌 The Knowledge Graph (Spatial Map)
Galaxy View: A 3D-rendered graph of your notes where nodes glow based on mastery.

Refractive Connections: Liquid filaments connect related notes through [[WikiLinks]].

FTS5 Search: Instant, full-text search across your entire brain using SQLite’s high-performance engine.

🛠️ Technical Architecture
The Data Layer (Local-First)
SQLite + UUIDs: Every note uses a Universally Unique Identifier to ensure conflict-free merging when importing/exporting between devices.

FTS5 Integration: Sub-millisecond search performance on thousands of records.

Atomic Timestamps: Every note carries its original created_at and updated_at timestamps across all exports.

The SRS Engine (FSRS)
Review Logs: Every swipe is logged in a dedicated review_stats table to track your forgetting curve and mastery over time.

Portable Stats: Learning statistics are exported alongside your notes to ensure your study progress is never reset.

Android 13+ & MIUI 14 Optimization
Scoped Storage: Clean handling of SQLite and images without broad file-system permissions.

AGSL Shaders: High-performance liquid refraction and Gaussian blurs rendered directly on the GPU.

MIUI Battery Logic: Specialized instructions for "No Restrictions" background scheduling to keep SRS reminders on time.

📦 Data Portability
You own your data. SpaRep provides robust tools to move your "Brain" wherever you go:

Full Archive: Export the entire SQLite database for 1:1 migration.

Human-Readable: Export to Markdown (.md) with YAML frontmatter for use in tools like Obsidian.

The "Brain Sync": Import logic that handles conflict resolution by comparing updated_at timestamps.

🚧 Development Roadmap
[x] Liquid Glass UI Components

[x] System Intent Ingestion

[x] SQLite FTS5 Search

[x] Image Attachment Support

[x] 3D Spatial Knowledge Graph

[x] "Burnout Guard" Load Balancing

🛡️ License
Designed for personal use. Local-first. Always.

"The glass isn't just a UI—it's a window into what you know."
