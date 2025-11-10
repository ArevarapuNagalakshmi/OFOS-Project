package com.Reviews.Review.Dto;

import java.util.Objects;

public class ReviewDto {
    private Long id;
    private String name;
    private String email;
    private double rating;
    private String comments;

    public ReviewDto(Long id, String name, String email, double rating, String comments) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.rating = rating;
        this.comments = comments;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ReviewDto reviewDto = (ReviewDto) o;
        return Double.compare(rating, reviewDto.rating) == 0 && Objects.equals(id, reviewDto.id) && Objects.equals(name, reviewDto.name) && Objects.equals(email, reviewDto.email) && Objects.equals(comments, reviewDto.comments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email, rating, comments);
    }

    @Override
    public String toString() {
        return "ReviewDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", rating=" + rating +
                ", comments='" + comments + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }
}
