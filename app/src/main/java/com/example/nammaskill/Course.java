package com.example.nammaskill;

public class Course {

    String id;
    String name;
    String duration;
    String category;
    String center;

    public Course() {
    }

    public Course(String id, String name, String duration, String category, String center) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.category = category;
        this.center = center;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDuration() {
        return duration;
    }

    public String getCategory() {
        return category;
    }

    public String getCenter() {
        return center;
    }
}