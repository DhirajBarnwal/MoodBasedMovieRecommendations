package com.moodmovie.model;

public class Movie {
    private Long id;
    private String title;
    private String mood;
    private int year;
    private String genre;
    private String description;
    private String posterUrl;  // New field
    
    public Movie() {}
    
    // Keep old constructor for backward compatibility
    public Movie(Long id, String title, String mood, int year, String genre, String description) {
        this.id = id;
        this.title = title;
        this.mood = mood;
        this.year = year;
        this.genre = genre;
        this.description = description;
        this.posterUrl = "https://via.placeholder.com/200x300/cccccc/666666?text=No+Poster";
    }
    
    // New constructor with posterUrl
    public Movie(Long id, String title, String mood, int year, String genre, String description, String posterUrl) {
        this.id = id;
        this.title = title;
        this.mood = mood;
        this.year = year;
        this.genre = genre;
        this.description = description;
        this.posterUrl = posterUrl;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getMood() { return mood; }
    public void setMood(String mood) { this.mood = mood; }
    
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }
}