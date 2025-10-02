package com.example.Assignment_Jadeja;

//This class represents a movie object
public class Movie {
    private String title;
    private int year;
    private String description;
    private int rating;

    public Movie() {}

    //Constructor to initialize movie objects
    public Movie(String title, int year, String description, int rating) {
        this.title = title;
        this.year = year;
        this.description = description;
        this.rating = rating;
    }

    //Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
}
