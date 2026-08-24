package com.mycompany.taller0.biblioteca.git;

public class Book extends Material {
    private String author;
    private boolean available;

    public Book(String code, String title, int publicationYear, String author) {
        super(code, title, publicationYear);
        this.author = author;
        this.available = true; // a new book starts as available
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return super.toString() + ", Author: " + author + ", Available: " + available;
    }
}