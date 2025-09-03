package com.example.NotesApp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.NotesApp.entity.Note;

public interface NoteRepository extends JpaRepository<Note, Long> {
	Optional<Note> findByPublicLinkId(String publicLinkId);
}
