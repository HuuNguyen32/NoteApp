package nhn.ntech.mynoteapp.presentation.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import nhn.ntech.mynoteapp.data.local.entity.NoteEntity;
import nhn.ntech.mynoteapp.data.repository.NoteRepository;

public class NoteViewModel extends AndroidViewModel {

    private NoteRepository noteRepository;

    private LiveData<List<NoteEntity>> allNotes;

    public NoteViewModel(@NonNull Application application) {
        super(application);
        noteRepository = new NoteRepository(application);
        allNotes = noteRepository.getAllNotes();
    }

    public void insert(NoteEntity note){
        noteRepository.insert(note);
    }

    public void update(NoteEntity note){
        noteRepository.update(note);
    }

    public void delete(NoteEntity note){
        noteRepository.delete(note);
    }

    public LiveData<List<NoteEntity>> getAllNotes(){
        return allNotes;
    }
}
