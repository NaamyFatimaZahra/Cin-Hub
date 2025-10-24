package org.cinehub.service;

import org.cinehub.exception.CategoryBusinessException;
import org.cinehub.exception.CategoryNotFoundException;
import org.cinehub.exception.CategoryRepositoryException;
import org.cinehub.exception.CategoryValidationException;
import org.cinehub.model.Category;
import org.cinehub.model.Film;
import org.cinehub.repository.CategoryRepository;
import org.cinehub.repository.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private FilmRepository filmRepository;


    public Category addCategory(Category category) {
        categoryRepository.findByName(category.getName()).ifPresent(existing -> {
            throw new CategoryValidationException("Une catégorie avec ce nom existe déjà !");
        });
        return categoryRepository.save(category);
    }


    public Category updateCategory(Long id, Category updatedCategory) {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Catégorie non trouvée avec l'ID : " + id));

        existingCategory.setName(updatedCategory.getName());
        existingCategory.setDescription(updatedCategory.getDescription());

        return categoryRepository.save(existingCategory);
    }


    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Catégorie non trouvée avec l'ID : " + id));

        Long filmCount = categoryRepository.countFilmsByCategoryId(id);
        if (filmCount > 0) {
            throw new CategoryBusinessException("Impossible de supprimer une catégorie contenant des films !");
        }

        try {
            categoryRepository.delete(category);
        } catch (Exception e) {
            throw new CategoryRepositoryException("Erreur lors de la suppression de la catégorie : " + e.getMessage());
        }
    }


    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }


    public List<Film> getFilmsByCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CategoryNotFoundException("Catégorie non trouvée avec l'ID : " + categoryId));

        return filmRepository.findByCategoryId(categoryId);
    }
}
