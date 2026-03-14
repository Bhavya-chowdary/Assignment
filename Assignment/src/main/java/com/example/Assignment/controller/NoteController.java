package com.example.Assignment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.Assignment.controller.entity.Note;
import com.example.Assignment.repository.NoteRepository;

@RestController
@RequestMapping("/api/v1/notes")
public class NoteController {

    @Autowired
    NoteRepository repo;

    @GetMapping
    public List<Note> getAll(){

        return repo.findAll();
    }

    @PostMapping
    public Note create(@RequestBody Note note){

        return repo.save(note);
    }

    @PutMapping("/{id}")
    public Note update(@PathVariable Long id,@RequestBody Note note){

        Note n=repo.findById(id).orElseThrow();

        n.setTitle(note.getTitle());
        n.setContent(note.getContent());

        return repo.save(n);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){

        repo.deleteById(id);
    }
}