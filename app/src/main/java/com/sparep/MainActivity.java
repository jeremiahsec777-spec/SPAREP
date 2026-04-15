package com.sparep;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewPager2 viewPager = findViewById(R.id.viewPager);

        List<NoteAdapter.NoteData> sampleNotes = new ArrayList<>();
        sampleNotes.add(new NoteAdapter.NoteData("BIOLOGY", "The process of [[photosynthesis]] converts light energy into chemical energy.", "This energy is stored in carbohydrate molecules, such as sugars..."));
        sampleNotes.add(new NoteAdapter.NoteData("PSYCHOLOGY", "The [[Zeigarnik effect]] states that people remember uncompleted or interrupted tasks better than completed ones.", "The mind wants closure."));
        sampleNotes.add(new NoteAdapter.NoteData("DEV", "A [[closure]] is the combination of a function bundled together (enclosed) with references to its surrounding state.", "Functions are first-class citizens."));

        viewPager.setAdapter(new NoteAdapter(sampleNotes));
    }
}
