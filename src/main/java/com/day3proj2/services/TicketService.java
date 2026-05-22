package com.day3proj2.services;

import com.day3proj2.exceptions.InvalidTitleException;
import com.day3proj2.models.Ticket;

import java.util.ArrayList;
import java.util.List;

public class TicketService {
    private final List<Ticket> tickets = new ArrayList<>();

    public void addTicket(String title, String owner) throws InvalidTitleException {
        if (title == null || title.isBlank()) throw new InvalidTitleException("Ticket title cannot be empty.");
        tickets.add(new Ticket(title, owner));
        System.out.println("Ticket added successfully.");
    }

    public void listTickets() {
        if (tickets.isEmpty()) {
            System.out.println("No tickets found.");
        } else {
            tickets.forEach(System.out::println);
        }
    }
}
