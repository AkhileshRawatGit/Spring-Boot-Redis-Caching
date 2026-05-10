package com.Caching.Service;

import com.Caching.Entity.Note;

import com.Caching.Repository.NoteRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepo repo;


    public Note createNote(Note note){
        return repo.save(note);
    }

    public List<Note> getAll(){
        return repo.findAll();
    }

    @Cacheable(value = "notes",key = "#id")
    public Note getById(Long id){
        Note note=repo.findById(id).orElseThrow(()->new RuntimeException("note not found"));
        return note;
    }

    @CacheEvict(value = "notes", key = "#id")
    public void deleteNote(Long id){

        repo.deleteById(id);

    }
}
