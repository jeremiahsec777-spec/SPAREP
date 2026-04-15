package com.sparep;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {
    private List<NoteData> notes;

    public static class NoteData {
        public String category;
        public String content;
        public String quote;

        public NoteData(String category, String content, String quote) {
            this.category = category;
            this.content = content;
            this.quote = quote;
        }
    }

    public NoteAdapter(List<NoteData> notes) {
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
        NoteData note = notes.get(position);
        holder.tvCategory.setText(note.category);
        holder.tvContent.setText(note.content);
        holder.tvQuote.setText(note.quote);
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
