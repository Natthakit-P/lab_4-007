package com.example.lab4;

public class Student extends User {
    private String studentId;
    private String major;

    public Student(String fullName, String gender, int age, String studentId, String major) {
        super(fullName, gender, age);
        this.studentId = studentId;
        this.major = major;
    }

    @Override
    public void getSummary() {
        System.out.println("Student: " + getFullName());
        System.out.println("Gender: " + getGender());
        System.out.println("Age: " + getAge());
        System.out.println("Student ID: " + studentId);
        System.out.println("Major: " + major);
    }
}