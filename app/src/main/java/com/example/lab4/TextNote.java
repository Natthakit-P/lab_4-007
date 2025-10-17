package com.example.lab4;

public class TextNote extends Note {
    private String textContent;

    public TextNote(String title, String createDate, String textContent) {
        super(title, createDate);
        this.textContent = textContent;
    }

    public String getTextContent() {
        return textContent;
    }

    public void setTextContent(String textContent) {
        if (!textContent.isEmpty()) {
            this.textContent = textContent;
        }
    }

    @Override
    public void display() {
        System.out.println(title + "; " + textContent + " (" + createdDate + ")");
    }
}
