package org.cinehub.repository;

import org.cinehub.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByName(String name);

    @Query("SELECT COUNT(f) FROM Film f WHERE f.category.idCategory = :categoryId")
    Long countFilmsByCategoryId(@Param("categoryId") Long categoryId);
}
