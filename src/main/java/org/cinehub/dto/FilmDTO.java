package org.cinehub.dto;

public class FilmDTO {
    private String title;
    private Integer releaseYear;
    private Integer duration;
    private String synopsis;
    private Double rating;
    private Long directorId;
    private Long categoryId;


    public FilmDTO() {}

    public FilmDTO(String title, Integer releaseYear, Integer duration, String synopsis, Double rating, Long directorId, Long categoryId) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.duration = duration;
        this.synopsis = synopsis;
        this.rating = rating;
        this.directorId = directorId;
        this.categoryId = categoryId;
    }


    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getReleaseYear() { return releaseYear; }
    public void setReleaseYear(Integer releaseYear) { this.releaseYear = releaseYear; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public String getSynopsis() { return synopsis; }
    public void setSynopsis(String synopsis) { this.synopsis = synopsis; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public Long getDirectorId() { return directorId; }
    public void setDirectorId(Long directorId) { this.directorId = directorId; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
}