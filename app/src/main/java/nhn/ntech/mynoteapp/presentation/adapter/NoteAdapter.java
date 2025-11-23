package nhn.ntech.mynoteapp.presentation.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import nhn.ntech.mynoteapp.R;
import nhn.ntech.mynoteapp.domain.model.Note;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.ViewHolder> {

    private ArrayList<Note> notes;

    public onItemLongClickListener onItemClickListener;

    public interface onItemLongClickListener{
        void onItemClick(Note note);
    }

    public NoteAdapter(ArrayList<Note> notes, onItemLongClickListener onItemClickListener) {
        this.notes = notes != null ? notes : new ArrayList<>();
        this.onItemClickListener = onItemClickListener;
    }

    @NonNull
    @Override
    public NoteAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_note, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteAdapter.ViewHolder holder, int position) {
        Note note = notes.get(position);
        holder.txtTitle.setText(note.getTitle());
        holder.txtContent.setText(note.getContent());
        holder.txtTimestamp.setText(note.getDate());
        holder.itemView.setOnClickListener(view -> {
            if (onItemClickListener != null){
                onItemClickListener.onItemClick(note);
            }
        });
    }

    @Override
    public int getItemCount() {
        return notes != null ? notes.size() : 0;
    }

    @SuppressLint("NotifyDataSetChanged")
    public void setNotes(ArrayList<Note> notes){
        this.notes = notes;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitle, txtContent, txtTimestamp;
        public ConstraintLayout constraintForeground;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtContent = itemView.findViewById(R.id.txtContent);
            txtTimestamp = itemView.findViewById(R.id.txtTimestamp);
            constraintForeground = itemView.findViewById(R.id.constraintForeground);
        }
    }

    public void removeItem(int index){
        notes.remove(index);
        notifyItemRemoved(index);
    }

    public void undoItem(Note note, int index){
        notes.add(index, note);
        notifyItemInserted(index);
    }
}
