package com.movieticket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "review_gen")
    @TableGenerator(name = "review_gen", table = "id_gen", pkColumnName = "gen_name",
                    valueColumnName = "gen_val", pkColumnValue = "review_id", allocationSize = 1)
    private int reviewId;

    private int customerId;
    private int movieId;
    private int rating;
    private String comment;
    private String reviewDate;

    public Review() {}

    // Same constructor as original Review
    public Review(int customerId, int movieId, int rating) {
        this.customerId = customerId;
        this.movieId = movieId;
        this.rating = rating;
        this.reviewDate = new java.util.Date().toString();
    }

    // Same addComment as original
    public void addComment(String comment) {
        this.comment = comment;
    }

    // Getters & Setters
    public int getReviewId() { return reviewId; }
    public void setReviewId(int reviewId) { this.reviewId = reviewId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public int getMovieId() { return movieId; }
    public void setMovieId(int movieId) { this.movieId = movieId; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getReviewDate() { return reviewDate; }
    public void setReviewDate(String reviewDate) { this.reviewDate = reviewDate; }
}
