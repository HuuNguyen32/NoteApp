package nhn.ntech.mynoteapp.presentation.ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import nhn.ntech.mynoteapp.R;
import nhn.ntech.mynoteapp.data.local.entity.NoteEntity;
import nhn.ntech.mynoteapp.domain.mapper.NoteMapper;
import nhn.ntech.mynoteapp.domain.model.Note;
import nhn.ntech.mynoteapp.presentation.adapter.NoteAdapter;
import nhn.ntech.mynoteapp.presentation.utils.ItemTouchHelperListener;
import nhn.ntech.mynoteapp.presentation.utils.RecyclerViewItemTouchHelper;
import nhn.ntech.mynoteapp.presentation.viewmodel.NoteViewModel;

public class MainActivity extends AppCompatActivity implements NoteAdapter.onItemLongClickListener, ItemTouchHelperListener {

    private Toolbar toolbar;
    private RecyclerView recyclerViewNote;
    private ImageView imageViewAdd;
    private NoteAdapter noteAdapter;
    private ArrayList<Note> notes = new ArrayList<>();
    private NoteViewModel noteViewModel;
    private static final int KEY_VALUE_UPDATE = 0;

    private static final int KEY_VALUE_ADD = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        mapping();
        noteViewModel = new ViewModelProvider(this).get(NoteViewModel.class);
        getNotes();
        setupRecyclerView();
        setupAdd();
        setSwipeToDelete();
    }

    private void setSwipeToDelete() {
        ItemTouchHelper.SimpleCallback simpleCallback = new RecyclerViewItemTouchHelper(
                ItemTouchHelper.UP | ItemTouchHelper.DOWN,
                ItemTouchHelper.LEFT,
                this);
        new ItemTouchHelper(simpleCallback).attachToRecyclerView(recyclerViewNote);
    }

    private void getNotes() {
        noteViewModel.getAllNotes().observe(this, noteEntities -> {
            notes.clear();
            List<Note> noteList = noteEntities.stream().map(NoteMapper::toDomain).collect(Collectors.toList());
            notes.addAll(noteList);
            noteAdapter.setNotes(notes);
        });
    }

    private void setupAdd() {
        imageViewAdd.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, AddNoteActivity.class);
            intent.putExtra("TYPE", KEY_VALUE_ADD);
            startActivity(intent);
        });
    }

    private void setupRecyclerView() {
        recyclerViewNote.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        noteAdapter = new NoteAdapter(notes, this);
        recyclerViewNote.setAdapter(noteAdapter);
        RecyclerView.ItemDecoration itemDecoration = new DividerItemDecoration(this, DividerItemDecoration.VERTICAL);
        recyclerViewNote.addItemDecoration(itemDecoration);
    }

    private void mapping(){
        toolbar = findViewById(R.id.toolbar);
        recyclerViewNote = findViewById(R.id.recyclerViewNote);
        imageViewAdd = findViewById(R.id.imageViewAdd);
    }

    @Override
    public void onItemClick(Note note) {
        Intent intent = new Intent(MainActivity.this, AddNoteActivity.class);
        intent.putExtra("TYPE", KEY_VALUE_UPDATE);
        intent.putExtra("NOTE", note);
        startActivity(intent);
    }

    @Override
    public void onMove(RecyclerView.ViewHolder from, RecyclerView.ViewHolder to) {
        int fromPosition = from.getBindingAdapterPosition();
        int toPosition = to.getBindingAdapterPosition();
        if (fromPosition != RecyclerView.NO_POSITION && toPosition != RecyclerView.NO_POSITION){
            Collections.swap(notes, fromPosition, toPosition);
            noteAdapter.notifyItemMoved(fromPosition, toPosition);
        }
    }

    @Override
    public void onSwipe(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof NoteAdapter.ViewHolder){
            String noteTitle = notes.get(viewHolder.getBindingAdapterPosition()).getTitle();
            Note note = notes.get(viewHolder.getBindingAdapterPosition());
            int indexDelete = viewHolder.getBindingAdapterPosition();

            noteAdapter.removeItem(indexDelete);
            noteViewModel.delete(NoteMapper.toEntity(note));
            Snackbar snackbar = Snackbar.make(recyclerViewNote, "Đã xóa ghi chú: "+noteTitle, Snackbar.LENGTH_LONG);
            snackbar.setAction("Hoàn tác", new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    noteAdapter.undoItem(note, indexDelete);
                    noteViewModel.insert(NoteMapper.toEntity(note));
                }
            }).setActionTextColor(Color.WHITE)
                    .setBackgroundTint(Color.BLACK)
                    .show();
        }
    }
}