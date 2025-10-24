package org.cinehub.controller;

import org.cinehub.dto.DirectorDTO;
import org.cinehub.dto.FilmDTO;
import org.cinehub.service.DirectorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/directors")
public class DirectorController {

    private final DirectorService directorService;

    public DirectorController(DirectorService directorService) {
        this.directorService = directorService;
    }

    @PostMapping
    public ResponseEntity<DirectorDTO> createDirector(@RequestBody DirectorDTO dto) {
        return new ResponseEntity<>(directorService.createDirector(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DirectorDTO>> getAllDirectors() {
        return ResponseEntity.ok(directorService.getAllDirectors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DirectorDTO> getDirectorById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(directorService.getDirectorById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DirectorDTO> updateDirector(@PathVariable("id") Long id, @RequestBody DirectorDTO dto) {
        return ResponseEntity.ok(directorService.updateDirector(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDirector(@PathVariable("id") Long id) {
        directorService.deleteDirector(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}/films")
    public ResponseEntity<List<FilmDTO>> getFilmography(@PathVariable("id") Long id) {
        List<FilmDTO> films = directorService.getFilmography(id);
        return ResponseEntity.ok(films);
    }
}
