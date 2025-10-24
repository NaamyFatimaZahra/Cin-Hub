package org.cinehub.service;

import org.cinehub.dto.DirectorDTO;
import org.cinehub.dto.FilmDTO;
import org.cinehub.exception.NotFoundException;
import org.cinehub.model.Director;
import org.cinehub.model.Film;
import org.cinehub.repository.DirectorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DirectorService {

    private final DirectorRepository directorRepository;

    public DirectorService(DirectorRepository directorRepository) {
        this.directorRepository = directorRepository;
    }


    public DirectorDTO createDirector(DirectorDTO dto) {
        Director director = new Director(dto.getFirstName(), dto.getLastName(),
                dto.getNationality(), dto.getBirthDate(),
                dto.getBiography());
        Director saved = directorRepository.save(director);
        dto.setId(saved.getIdDirector());
        return dto;
    }


    public List<DirectorDTO> getAllDirectors() {
        return directorRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }


    public DirectorDTO getDirectorById(Long id) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Director not found with id " + id));
        return toDTO(director);
    }


    public DirectorDTO updateDirector(Long id, DirectorDTO dto) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Director not found with id " + id));
        director.setFirstName(dto.getFirstName());
        director.setLastName(dto.getLastName());
        director.setNationality(dto.getNationality());
        director.setBirthDate(dto.getBirthDate());
        director.setBiography(dto.getBiography());
        directorRepository.save(director);
        return toDTO(director);
    }


    public void deleteDirector(Long id) {
        if (!directorRepository.existsById(id)) {
            throw new NotFoundException("Director not found with id " + id);
        }
        directorRepository.deleteById(id);
    }
    public List<FilmDTO> getFilmography(Long directorId) {
        Director director = directorRepository.findById(directorId)
                .orElseThrow(() -> new NotFoundException("Director not found with id " + directorId));

        return director.getFilms()
                .stream()
                .map(this::toFilmDTO)
                .collect(Collectors.toList());
    }


    private DirectorDTO toDTO(Director director) {
        DirectorDTO dto = new DirectorDTO();
        dto.setId(director.getIdDirector());
        dto.setFirstName(director.getFirstName());
        dto.setLastName(director.getLastName());
        dto.setNationality(director.getNationality());
        dto.setBirthDate(director.getBirthDate());
        dto.setBiography(director.getBiography());
        return dto;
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
