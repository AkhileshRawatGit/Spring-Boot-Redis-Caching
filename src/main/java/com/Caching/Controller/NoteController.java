package com.Caching.Controller;

import com.Caching.Entity.Note;
import com.Caching.Service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService service;

    @PostMapping("/post")
    public ResponseEntity<Note>createNote(@RequestBody Note note){
        return ResponseEntity.ok(service.createNote(note));
    }

    @GetMapping("/get")
    public ResponseEntity<List<Note>>getAll(){

        return ResponseEntity.ok(service.getAll());
    }


    @GetMapping("/get/{id}")
    public ResponseEntity<Note>getById(@PathVariable Long id){
        return ResponseEntity.ok(service.getById(id));
    }

    @CacheEvict(value = "notes",key = "#id")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>deleteById(@PathVariable Long id){
        service.deleteNote(id);
        return ResponseEntity.ok("note deleted");
    }
}
