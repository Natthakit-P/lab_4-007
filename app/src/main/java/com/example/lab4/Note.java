package com.example.lab4;

public abstract class Note {
    // Attribute
    protected String title;
    protected String createdDate;

    // Constructor
    public Note(String title, String createdDate) {
        this.title = title;
        this.createdDate = createdDate;
    }

    // Method
    String getTitle() {
        return title;
    }

    void setTiTle(String title) {
        this.title = title;
    }

    public abstract void display();
}
