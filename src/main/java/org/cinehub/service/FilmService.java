package org.cinehub.service;

import org.cinehub.dto.FilmDTO;
import org.cinehub.exception.FilmNotFoundException;
import org.cinehub.exception.FilmValidationException;
import org.cinehub.model.Category;
import org.cinehub.model.Director;
import org.cinehub.model.Film;
import org.cinehub.repository.CategoryRepository;
import org.cinehub.repository.DirectorRepository;
import org.cinehub.repository.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class FilmService {

    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private DirectorRepository directorRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public Film addFilm(FilmDTO filmDTO) {
        if (filmDTO.getTitle() == null || filmDTO.getTitle().isEmpty()) {
            throw new FilmValidationException("Le titre du film est obligatoire");
        }

        Film film = new Film();
        film.setTitle(filmDTO.getTitle());
        film.setReleaseYear(filmDTO.getReleaseYear());
        film.setDuration(filmDTO.getDuration());
        film.setRating(filmDTO.getRating());
        film.setSynopsis(filmDTO.getSynopsis());

        Director director = directorRepository.findById(filmDTO.getDirectorId())
                .orElseThrow(() -> new FilmNotFoundException("Réalisateur non trouvé avec l'ID: " + filmDTO.getDirectorId()));
        film.setDirector(director);

        Category category = categoryRepository.findById(filmDTO.getCategoryId())
                .orElseThrow(() -> new FilmNotFoundException("Catégorie non trouvée avec l'ID: " + filmDTO.getCategoryId()));
        film.setCategory(category);

        if (!film.isValid()) {
            throw new FilmValidationException("Les données du film ne sont pas valides");
        }

        return filmRepository.save(film);
    }

    @Transactional(readOnly = true)
    public Film getFilmById(Long id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new FilmNotFoundException("Film non trouvé avec l'ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<Film> filterFilms(String title, Integer year, Double minRating, Long categoryId, Long directorId) {
        List<Film> films = filmRepository.findAll();

        if (films.isEmpty()) {
            throw new FilmNotFoundException("Aucun film trouvé dans la base de données");
        }

        return films.stream()
                .filter(f -> title == null || f.getTitle().toLowerCase().contains(title.toLowerCase()))
                .filter(f -> year == null || f.getReleaseYear() == year)
                .filter(f -> minRating == null || f.getRating() >= minRating)
                .filter(f -> categoryId == null || f.getCategory().getIdCategory().equals(categoryId))
                .filter(f -> directorId == null || f.getDirector().getIdDirector().equals(directorId))
                .toList();
    }

    public void deleteFilm(Long id) {
        if (!filmRepository.existsById(id)) {
            throw new FilmNotFoundException("Film non trouvé avec l'ID: " + id);
        }
        filmRepository.deleteById(id);
    }
}
