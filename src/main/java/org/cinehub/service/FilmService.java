package org.cinehub.service;

import org.cinehub.dto.FilmDTO;
import org.cinehub.exception.*;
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
import java.util.stream.Collectors;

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

        try {
            Director director = directorRepository.findById(filmDTO.getDirectorId())
                    .orElseThrow(() -> new FilmNotFoundException("Réalisateur non trouvé avec l'ID: " + filmDTO.getDirectorId()));
            film.setDirector(director);

            Category category = categoryRepository.findById(filmDTO.getCategoryId())
                    .orElseThrow(() -> new FilmNotFoundException("Catégorie non trouvée avec l'ID: " + filmDTO.getCategoryId()));
            film.setCategory(category);

            if (!film.isValid()) {
                throw new FilmBusinessException("Le film ne respecte pas les règles métier (ex: note > 10, durée <= 0)");
            }

            return filmRepository.save(film);

        } catch (RuntimeException ex) {
            throw new FilmRepositoryException("Erreur lors de la persistance du film", ex);
        }
    }

    @Transactional(readOnly = true)
    public Film getFilmById(Long id) {
        return filmRepository.findById(id).orElseThrow(() -> new FilmNotFoundException("Film non trouvé avec l'ID: " + id));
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
                .collect(Collectors.toList());
    }


    public void deleteFilm(Long id) {
        if (!filmRepository.existsById(id)) {
            throw new FilmNotFoundException("Film non trouvé avec l'ID: " + id);
        }

        try {
            filmRepository.deleteById(id);
        } catch (RuntimeException ex) {
            throw new FilmRepositoryException("Impossible de supprimer le film en base", ex);
        }
    }

    @Transactional(readOnly = true)
    public List<Film> getAllFilms() {
        List<Film> films = filmRepository.findAll();
        if (films.isEmpty()) {
            throw new FilmNotFoundException("Aucun film trouvé dans la base de données");
        }
        return films;
    }

    @Transactional(readOnly = true)
    public List<Film> searchByTitle(String title) {
        List<Film> films = filmRepository.findByTitleContainingIgnoreCase(title);
        if (films.isEmpty()) {
            throw new FilmNotFoundException("Aucun film trouvé avec le titre contenant: " + title);
        }
        return films;
    }

    @Transactional(readOnly = true)
    public List<Film> filterByYear(int year) {
        List<Film> films = filmRepository.findByReleaseYear(year);
        if (films.isEmpty()) {
            throw new FilmNotFoundException("Aucun film trouvé pour l'année: " + year);
        }
        return films;
    }

    @Transactional(readOnly = true)
    public List<Film> filterByMinRating(double minRating) {
        List<Film> films = filmRepository.findByRatingGreaterThanEqual(minRating);
        if (films.isEmpty()) {
            throw new FilmNotFoundException("Aucun film trouvé avec une note >= " + minRating);
        }
        return films;
    }

    @Transactional(readOnly = true)
    public List<Film> filterByCategory(Long categoryId) {
        List<Film> films = filmRepository.findByCategoryId(categoryId);
        if (films.isEmpty()) {
            throw new FilmNotFoundException("Aucun film trouvé pour la catégorie ID: " + categoryId);
        }
        return films;
    }

    @Transactional(readOnly = true)
    public List<Film> filterByDirector(Long directorId) {
        List<Film> films = filmRepository.findByDirectorId(directorId);
        if (films.isEmpty()) {
            throw new FilmNotFoundException("Aucun film trouvé pour le réalisateur ID: " + directorId);
        }
        return films;
    }

    @Transactional(readOnly = true)
    public List<Film> getTopRatedFilms() {
        List<Film> films = filmRepository.findTopRatedFilms();
        if (films.isEmpty()) {
            throw new FilmNotFoundException("Aucun film top-rated trouvé");
        }
        return films;
    }

    @Transactional(readOnly = true)
    public List<Film> getRecentFilms() {
        List<Film> films = filmRepository.findRecentFilms();
        if (films.isEmpty()) {
            throw new FilmNotFoundException("Aucun film récent trouvé");
        }
        return films;
    }
    @Transactional
    public Film updateFilm(Long id, FilmDTO filmDTO) {
        Film existingFilm = filmRepository.findById(id)
                .orElseThrow(() -> new FilmNotFoundException("Film non trouvé avec l'ID: " + id));

        existingFilm.setTitle(filmDTO.getTitle());
        existingFilm.setReleaseYear(filmDTO.getReleaseYear());
        existingFilm.setDuration(filmDTO.getDuration());
        existingFilm.setRating(filmDTO.getRating());
        existingFilm.setSynopsis(filmDTO.getSynopsis());

        Director director = directorRepository.findById(filmDTO.getDirectorId())
                .orElseThrow(() -> new FilmNotFoundException("Réalisateur non trouvé avec l'ID: " + filmDTO.getDirectorId()));
        existingFilm.setDirector(director);

        Category category = categoryRepository.findById(filmDTO.getCategoryId())
                .orElseThrow(() -> new FilmNotFoundException("Catégorie non trouvée avec l'ID: " + filmDTO.getCategoryId()));
        existingFilm.setCategory(category);

        if (!existingFilm.isValid()) {
            throw new FilmValidationException("Les données du film ne sont pas valides");
        }

        return filmRepository.save(existingFilm);
    }

    public List<FilmDTO> getFilmography(Long directorId) {
        Director director = directorRepository.findById(directorId)
                .orElseThrow(() -> new NotFoundException("Director not found with id " + directorId));

        return director.getFilms().stream()
                .map(this::toFilmDTO)
                .collect(Collectors.toList());
    }
    private FilmDTO toFilmDTO(Film film) {
        FilmDTO dto = new FilmDTO();
        dto.setTitle(film.getTitle());
        dto.setReleaseYear(film.getReleaseYear() != null ? film.getReleaseYear() : null);
        dto.setDuration(film.getDuration());
        dto.setSynopsis(film.getSynopsis());
        dto.setRating(film.getRating());
        dto.setDirectorId(film.getDirector() != null ? film.getDirector().getIdDirector() : null);
        dto.setCategoryId(film.getCategory() != null ? film.getCategory().getIdCategory() : null);
        return dto;
    }

}
