package org.cinehub.dto;

import java.util.List;

public class CategoryDTO {

    private Long idCategory;
    private String name;
    private String description;

    private List<FilmDTO> films;

    public CategoryDTO() {
    }

    public CategoryDTO(Long idCategory, String name, String description) {
        this.idCategory = idCategory;
        this.name = name;
        this.description = description;
    }

    public CategoryDTO(Long idCategory, String name, String description, List<FilmDTO> films) {
        this.idCategory = idCategory;
        this.name = name;
        this.description = description;
        this.films = films;
    }

    public Long getIdCategory() {
        return idCategory;
    }

    public void setIdCategory(Long idCategory) {
        this.idCategory = idCategory;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<FilmDTO> getFilms() {
        return films;
    }

    public void setFilms(List<FilmDTO> films) {
        this.films = films;
    }
}
