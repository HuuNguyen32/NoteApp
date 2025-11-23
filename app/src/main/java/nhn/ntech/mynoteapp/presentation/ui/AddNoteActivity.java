package nhn.ntech.mynoteapp.presentation.ui;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;

import nhn.ntech.mynoteapp.R;
import nhn.ntech.mynoteapp.data.local.entity.NoteEntity;
import nhn.ntech.mynoteapp.domain.model.Note;
import nhn.ntech.mynoteapp.presentation.viewmodel.NoteViewModel;

public class AddNoteActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private TextView txtTitle;
    private TextInputEditText editTextTitle, editTextContent;
    private AppCompatButton btnSubmit;
    private NoteViewModel noteViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);
        mapping();
        noteViewModel = new ViewModelProvider(this).get(NoteViewModel.class);
        int type = getIntent().getIntExtra("TYPE", 1);
        if (type == 0){
            txtTitle.setText(getString(R.string.update_note_title));
            btnSubmit.setText(getString(R.string.update_note_title));
            Note note = (Note) getIntent().getSerializableExtra("NOTE");
            if (note != null){
                editTextTitle.setText(note.getTitle());
                editTextContent.setText(note.getContent());
            }
        }
        setupToolbar();
        setupSubmit(type);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (ev.getAction() == MotionEvent.ACTION_DOWN){
            View view = getCurrentFocus();
            if (view instanceof TextInputEditText){
                Rect outRect = new Rect();
                view.getGlobalVisibleRect(outRect);
                if (!outRect.contains((int)ev.getRawX(), (int)ev.getRawY())){
                    view.clearFocus();
                    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    private void setupSubmit(int type) {
        btnSubmit.setOnClickListener(view -> {
            String title = Objects.requireNonNull(editTextTitle.getText()).toString().trim();
            String content = Objects.requireNonNull(editTextContent.getText()).toString().trim();
            long timestamp = System.currentTimeMillis();
            Note note = (Note) getIntent().getSerializableExtra("NOTE");
            if (type == 0 && note != null){
                NoteEntity noteEntity = new NoteEntity(note.getId(), title, content, timestamp);
                noteViewModel.update(noteEntity);
                Toast.makeText(AddNoteActivity.this, "Sửa thành công!", Toast.LENGTH_SHORT).show();
            }else{
                NoteEntity noteEntity = new NoteEntity(title, content, timestamp);
                noteViewModel.insert(noteEntity);
                Toast.makeText(AddNoteActivity.this, "Thêm thành công!", Toast.LENGTH_SHORT).show();
            }
            finish();
        });
    }

    private void setupToolbar() {
        toolbar.setNavigationOnClickListener(view -> finish());
    }

    private void mapping(){
        toolbar = findViewById(R.id.toolbar);
        txtTitle = findViewById(R.id.txtTitle);
        editTextTitle = findViewById(R.id.editTextTitle);
        editTextContent = findViewById(R.id.editTextContent);
        btnSubmit = findViewById(R.id.btnSubmit);
    }
}