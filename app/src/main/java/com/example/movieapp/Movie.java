package com.example.movieapp;

// This class represents a single movie object
public class Movie {

    private String title;
    private Integer year;
    private String genre;
    private String poster;

    // Constructor
    public Movie(String title, Integer year, String genre, String poster) {
        this.title = title;
        this.year = year;
        this.genre = genre;
        this.poster = poster;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public Integer getYear() {
        return year;
    }

    public String getGenre() {
        return genre;
    }

    public String getPoster() {
        return poster;
    }
}