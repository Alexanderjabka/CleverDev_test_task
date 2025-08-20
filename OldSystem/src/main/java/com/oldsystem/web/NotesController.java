package com.oldsystem.web;

import com.oldsystem.entity.Note;
import com.oldsystem.repository.NotesRepository;
import com.oldsystem.web.dto.GetNotesByClientRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Component
public class NotesController {
    private final NotesRepository notesRepository;

    public NotesController(NotesRepository notesRepository) {
        this.notesRepository = notesRepository;
    }

    @PostMapping("/notes")
    public List<Note> getNotes(@RequestBody GetNotesByClientRequest request){
        return notesRepository.findNotesByRequest(request);
    }

}
