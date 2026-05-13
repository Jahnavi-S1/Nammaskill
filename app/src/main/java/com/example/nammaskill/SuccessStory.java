package com.example.nammaskill;

public class SuccessStory {

    String title;
    String description;
    String salary;

    public SuccessStory(String title, String description, String salary) {
        this.title = title;
        this.description = description;
        this.salary = salary;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getSalary() {
        return salary;
    }
}