package com.airtribe.ridewise.model;

public class Rider {

    private final String id;
    private final String name;
    private final double location;

    public Rider(String id, String name, double location) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Rider name cannot be empty"
            );
        }

        this.id = id;
        this.name = name;
        this.location = location;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return "Rider{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", location=" + location +
                '}';
    }
}