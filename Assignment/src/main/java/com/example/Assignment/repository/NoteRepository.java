package com.example.Assignment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Assignment.controller.entity.Note;

public interface NoteRepository extends JpaRepository<Note,Long>{

}