package org.cinehub.repository;

import org.cinehub.model.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FilmRepository extends JpaRepository<Film, Long> {

    List<Film> findByTitleContainingIgnoreCase(String title);

    List<Film> findByReleaseYear(Integer year);

    List<Film> findByRatingGreaterThanEqual(Double minRating);

    @Query("SELECT f FROM Film f WHERE f.category.idCategory = :categoryId")
    List<Film> findByCategoryId(@Param("categoryId") Long categoryId);

    @Query("SELECT f FROM Film f WHERE f.director.idDirector = :directorId")
    List<Film> findByDirectorId(@Param("directorId") Long directorId);

    Optional<Film> findByTitle(String title);

    @Query("SELECT f FROM Film f WHERE f.releaseYear = :year AND f.category.idCategory = :categoryId")
    List<Film> findByYearAndCategory(@Param("year") Integer year, @Param("categoryId") Long categoryId);

    @Query("SELECT f FROM Film f WHERE f.rating IS NOT NULL ORDER BY f.rating DESC")
    List<Film> findTopRatedFilms();

    @Query("SELECT f FROM Film f WHERE f.releaseYear IS NOT NULL ORDER BY f.releaseYear DESC")
    List<Film> findRecentFilms();
}