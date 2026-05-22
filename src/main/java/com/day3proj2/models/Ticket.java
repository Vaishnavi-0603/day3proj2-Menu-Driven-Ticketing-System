package com.day3proj2.models;

public class Ticket {
    private static int counter = 1;
    private int id;
    private String title;
    private String owner;

    public Ticket(String title, String owner) {
        this.id = counter++;
        this.title = title;
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "[#" + id + "] " + title + " (by " + owner + ")";
    }
}
