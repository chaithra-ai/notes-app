package com.example.NotesApp;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.NotesApp.entity.Note;
import com.example.NotesApp.repository.NoteRepository;

@Service
public class NoteService {
	private final NoteRepository repository;

	public NoteService(NoteRepository repository) {
		this.repository = repository;
	}

	public Note createNote(NoteDto dto) {
		Note note = new Note();
		note.setTitle(dto.getTitle());
		note.setContent(dto.getContent());
		note.setCreatedAt(LocalDateTime.now());
		note.setUpdatedAt(LocalDateTime.now());
		return repository.save(note);
	}

	public List<Note> getAllNotes() {
		return repository.findAll();
	}

	public Note getNoteById(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Note updateNote(Long id, NoteDto dto) {
		Note note = repository.findById(id).orElse(null);
		if (note != null) {
			note.setTitle(dto.getTitle());
			note.setContent(dto.getContent());
			note.setUpdatedAt(LocalDateTime.now());
			return repository.save(note);
		}
		return null;
	}

	public boolean deleteNote(Long id) {
		if (repository.existsById(id)) {
			repository.deleteById(id);
			return true;
		}
		return false;
	}

	public Note getNoteByPublicLink(String publicLinkId) {
		return repository.findByPublicLinkId(publicLinkId).orElse(null);
	}
}
