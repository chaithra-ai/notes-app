package com.example.NotesApp;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.NotesApp.entity.Note;

import java.util.List;

@RestController
@RequestMapping("/notes")
@CrossOrigin(origins = "*")
public class NoteController {
	private final NoteService service;

	public NoteController(NoteService service) {
		this.service = service;
	}

	@PostMapping("/")
	public Note create(@RequestBody NoteDto dto) {
		return service.createNote(dto);
	}

	@GetMapping("/")
	public List<Note> getAll() {
		return service.getAllNotes();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Note> getById(@PathVariable Long id) {
		Note note = service.getNoteById(id);
		if (note == null)
			return ResponseEntity.notFound().build();
		return ResponseEntity.ok(note);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Note> update(@PathVariable Long id, @RequestBody NoteDto dto) {
		Note note = service.updateNote(id, dto);
		if (note == null)
			return ResponseEntity.notFound().build();
		return ResponseEntity.ok(note);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id) {
		if (service.deleteNote(id))
			return ResponseEntity.ok().build();
		return ResponseEntity.notFound().build();
	}

	@GetMapping("/share/{publicLinkId}")
	public ResponseEntity<Note> share(@PathVariable String publicLinkId) {
		Note note = service.getNoteByPublicLink(publicLinkId);
		if (note == null)
			return ResponseEntity.notFound().build();
		return ResponseEntity.ok(note);
	}
}
