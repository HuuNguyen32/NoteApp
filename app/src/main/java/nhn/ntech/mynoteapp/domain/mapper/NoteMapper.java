package nhn.ntech.mynoteapp.domain.mapper;

import nhn.ntech.mynoteapp.data.local.entity.NoteEntity;
import nhn.ntech.mynoteapp.domain.model.Note;

public class NoteMapper {
    public static Note toDomain(NoteEntity noteEntity){
        return new Note(
                noteEntity.getId(),
                noteEntity.getTitle(),
                noteEntity.getContent(),
                noteEntity.getTimestamp()
        );
    }

    public static NoteEntity toEntity(Note note){
        return new NoteEntity(
                note.getId(),
                note.getTitle(),
                note.getContent(),
                note.getTimestamp()
        );
    }
}
