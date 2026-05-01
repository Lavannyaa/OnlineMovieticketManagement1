package com.movieticket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "movie_gen")
    @TableGenerator(name = "movie_gen", table = "id_gen", pkColumnName = "gen_name",
                    valueColumnName = "gen_val", pkColumnValue = "movie_id", allocationSize = 1)
    private int movieId;

    private String movieName;
    private String language;
    private String genre;
    private String director;
    private int duration;
    private double rating;

    public Movie() {}

    // Same constructor as original
    public Movie(String movieName, String language, String genre, int duration) {
        this.movieName = movieName;
        this.language = language;
        this.genre = genre;
        this.duration = duration;
        this.rating = 0.0;
    }

    // Getters & Setters
    public int getMovieId() { return movieId; }
    public void setMovieId(int movieId) { this.movieId = movieId; }

    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
}
