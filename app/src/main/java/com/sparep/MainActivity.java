package com.sparep;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.sparep.data.Note;
import com.sparep.data.NoteRepository;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "SpaRep_MainActivity";
    private NoteRepository repository;
    private ViewPager2 viewPager;
    private List<Note> notes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        repository = new NoteRepository(this);
        notes = repository.getAllNotes();

        Log.d(TAG, "Notes found in DB: " + notes.size());

        if (notes.isEmpty()) {
            Log.d(TAG, "Seeding database with sample notes");
            repository.insertNote(new Note("BIOLOGY", "The process of [[photosynthesis]] converts light energy into chemical energy.", "Light energy to chemical energy."));
            repository.insertNote(new Note("PSYCHOLOGY", "The [[Zeigarnik effect]] states that people remember uncompleted tasks better.", "Closure is key."));
            repository.insertNote(new Note("DEV", "A [[closure]] is a function bundled with its environment.", "First-class citizens."));
            notes = repository.getAllNotes();
            Log.d(TAG, "Notes after seeding: " + notes.size());
        }

        viewPager = findViewById(R.id.viewPager);
        NoteAdapter adapter = new NoteAdapter(notes);
        viewPager.setAdapter(adapter);

        findViewById(R.id.btnAgain).setOnClickListener(v -> rateNote(1));
        findViewById(R.id.btnHard).setOnClickListener(v -> rateNote(2));
        findViewById(R.id.btnGood).setOnClickListener(v -> rateNote(3));
        findViewById(R.id.btnEasy).setOnClickListener(v -> rateNote(4));
    }

    private void rateNote(int rating) {
        int currentItem = viewPager.getCurrentItem();
        if (currentItem < notes.size()) {
            Note note = notes.get(currentItem);
            Log.d(TAG, "Rating note: " + note.id + " with rating: " + rating);
            repository.updateNoteRating(note, rating);

            if (currentItem + 1 < notes.size()) {
                viewPager.setCurrentItem(currentItem + 1);
            } else {
                Log.d(TAG, "All notes in current session reviewed.");
            }
        }
    }
}
