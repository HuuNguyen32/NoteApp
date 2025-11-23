package nhn.ntech.mynoteapp.data.local;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import nhn.ntech.mynoteapp.data.local.dao.NoteDao;
import nhn.ntech.mynoteapp.data.local.entity.NoteEntity;

@Database(
        entities = {NoteEntity.class},
        version = 1
)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase instance;
    public abstract NoteDao noteDao();

    public static final ExecutorService executor = Executors.newFixedThreadPool(4);

    public static AppDatabase getInstance(Context context){
        if (instance == null){
            synchronized (AppDatabase.class){
               if (instance == null){
                   instance = Room.databaseBuilder(
                                   context.getApplicationContext(),
                                   AppDatabase.class,
                                   "note_database")
                           .fallbackToDestructiveMigration()
                           .build();
               }
            }
        }
        return instance;
    }
}
