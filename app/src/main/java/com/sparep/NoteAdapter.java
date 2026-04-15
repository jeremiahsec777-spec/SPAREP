package com.sparep;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.sparep.data.Note;
import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {
    private List<Note> notes;

    public NoteAdapter(List<Note> notes) {
        this.notes = notes;
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_note, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        Note note = notes.get(position);
        holder.tvCategory.setText(note.category != null ? note.category.toUpperCase() : "GENERAL");

        String content = note.content != null ? note.content : "";
        // Simple cloze handling for display
        String styledContent = content.replaceAll("\\[\\[(.*?)\\]\\]", "<font color='#00CED1'><b></b></font>");
        holder.tvContent.setText(Html.fromHtml(styledContent, Html.FROM_HTML_MODE_LEGACY));

        holder.tvQuote.setText(note.title);
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }

    static class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategory, tvContent, tvQuote;

        public NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvContent = itemView.findViewById(R.id.tvContent);
            tvQuote = itemView.findViewById(R.id.tvQuote);
        }
    }
}
