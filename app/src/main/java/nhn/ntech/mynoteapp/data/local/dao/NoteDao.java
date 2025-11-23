package nhn.ntech.mynoteapp.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import nhn.ntech.mynoteapp.data.local.entity.NoteEntity;

@Dao
public interface NoteDao {
    @Query("SELECT * FROM notes ORDER BY timestamp DESC") // LẤY TOÀN BỘ NOTES VÀ SẮP XẾP THEO TIME
    LiveData<List<NoteEntity>> getAllNotes();

    @Query("SELECT * FROM notes WHERE id = :id")
    LiveData<NoteEntity> getNoteById(int id);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(NoteEntity note);

    @Update
    void update(NoteEntity note);

    @Delete
    void delete(NoteEntity note);
}
