package com.example.library;

import io.micronaut.core.annotation.Nullable;
import io.micronaut.data.annotation.*;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Serdeable
@MappedEntity("movies")
public class Movie {

    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message = "Movie title cannot be empty")
    @Size(max = 255)
    private String title;

    @Nullable
    @Size(max = 255)
    private String director;

    @Nullable
    @Min(1888)
    @Max(2100)
    @MappedProperty("release_year")
    private Integer year;

    @Nullable
    @Size(max = 255)
    private String genre;

    private boolean watched;

    @Nullable
    @Min(1)
    @Max(10)
    private Integer rating;

    @Nullable
    @Size(max = 1000)
    @Pattern(regexp = "https?://.+", message = "Poster must be a web link")
    private String posterUrl;

    @Nullable
    @Size(max = 1000)
    private String notes;

    private boolean favorite;

    @Nullable
    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(@Nullable String posterUrl) { this.posterUrl = posterUrl; }

    @Nullable
    public String getNotes() { return notes; }
    public void setNotes(@Nullable String notes) { this.notes = notes; }

    public boolean isFavorite() { return favorite; }
    public void setFavorite(boolean favorite) { this.favorite = favorite; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    @Nullable
    public String getDirector() { return director; }
    public void setDirector(@Nullable String director) { this.director = director; }

    @Nullable
    public Integer getYear() { return year; }
    public void setYear(@Nullable Integer year) { this.year = year; }

    @Nullable
    public String getGenre() { return genre; }
    public void setGenre(@Nullable String genre) { this.genre = genre; }

    @Nullable
    public Integer getRating() { return rating; }
    public void setRating(@Nullable Integer rating) { this.rating = rating; }

    public boolean isWatched() { return watched; }
    public void setWatched(boolean watched) { this.watched = watched; }
}
