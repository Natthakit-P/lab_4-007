package com.example.lab4;

public class Teacher extends User {
    private String subject;

    public Teacher(String fullName, String gender, int age, String subject) {
        super(fullName, gender, age);
        this.subject = subject;
    }

    @Override
    public void getSummary() {
        System.out.println("Teacher: " + getFullName());
        System.out.println("Teaches: " + subject);
    }
}
