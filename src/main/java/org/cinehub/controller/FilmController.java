package org.cinehub.controller;

import org.cinehub.dto.FilmDTO;
import org.cinehub.model.Film;
import org.cinehub.service.FilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/films")
@CrossOrigin(origins = "*")
public class FilmController {

    @Autowired
    private FilmService filmService;

    @PostMapping
    public ResponseEntity<Film> addFilm(@RequestBody FilmDTO filmDTO) {

            Film newFilm = filmService.addFilm(filmDTO);
            return new ResponseEntity<>(newFilm, HttpStatus.CREATED);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Film> getFilm(@PathVariable("id") Long id) {

            Film film = filmService.getFilmById(id);
            return new ResponseEntity<>(film, HttpStatus.OK);

    }


    @GetMapping
    public ResponseEntity<List<Film>> getAllFilms() {

            List<Film> films = filmService.getAllFilms();
            return new ResponseEntity<>(films, HttpStatus.OK);

    }


    @GetMapping("/search")
    public ResponseEntity<List<Film>> searchFilmByTitle(@RequestParam("title") String title) {

            List<Film> films = filmService.searchByTitle(title);
            return new ResponseEntity<>(films, HttpStatus.OK);

    }


    @GetMapping("/filter/year")
    public ResponseEntity<List<Film>> filterByYear(@RequestParam("releaseYear") int year) {

            List<Film> films = filmService.filterByYear(year);
            return new ResponseEntity<>(films, HttpStatus.OK);

    }


    @GetMapping("/filter/rating")
    public ResponseEntity<List<Film>> filterByMinRating(@RequestParam("minRating") double minRating) {

            List<Film> films = filmService.filterByMinRating(minRating);
            return new ResponseEntity<>(films, HttpStatus.OK);

    }

    @GetMapping("/filter/category/{categoryId}")
    public ResponseEntity<List<Film>> filterByCategory(@PathVariable("categoryId") Long categoryId) {

            List<Film> films = filmService.filterByCategory(categoryId);
            return new ResponseEntity<>(films, HttpStatus.OK);

    }

    @GetMapping("/filter/director/{directorId}")
    public ResponseEntity<List<Film>> filterByDirector(@PathVariable("directorId") Long directorId) {

            List<Film> films = filmService.filterByDirector(directorId);
            return new ResponseEntity<>(films, HttpStatus.OK);

    }

    @PutMapping("/{id}")
    public ResponseEntity<Film> updateFilm(@PathVariable("id") Long id, @RequestBody FilmDTO filmDTO) {

            Film updatedFilm = filmService.updateFilm(id, filmDTO);
            return new ResponseEntity<>(updatedFilm, HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFilm(@PathVariable("id") Long id) {

            filmService.deleteFilm(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

    @GetMapping("/top-rated")
    public ResponseEntity<List<Film>> getTopRatedFilms() {

            List<Film> films = filmService.getTopRatedFilms();
            return new ResponseEntity<>(films, HttpStatus.OK);

    }


    @GetMapping("/recent")
    public ResponseEntity<List<Film>> getRecentFilms() {

            List<Film> films = filmService.getRecentFilms();
            return new ResponseEntity<>(films, HttpStatus.OK);

    }


    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("✅ API CineHub is working!");
    }
}
