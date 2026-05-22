package com.day3proj2;

import com.day3proj2.exceptions.InvalidAgeException;
import com.day3proj2.exceptions.InvalidTitleException;
import com.day3proj2.models.User;
import com.day3proj2.services.TicketService;
import com.day3proj2.services.UserService;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Scanner;

public class App {
    private static final String LOG_FILE = "error.log";
    private static User currentUser = null;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService();
        TicketService ticketService = new TicketService();

        // Phase: Register users in a loop
        System.out.println("=== User Registration (type 'exit' to stop) ===");
        while (true) {
            System.out.print("Enter username (or 'exit'): ");
            String username = scanner.nextLine().trim();
            if (username.equalsIgnoreCase("exit")) break;

            System.out.print("Enter age: ");
            try {
                int age = Integer.parseInt(scanner.nextLine().trim());
                currentUser = userService.registerUser(username, age);
                System.out.println("Registered: " + currentUser);
            } catch (InvalidAgeException e) {
                System.out.println("Error: " + e.getMessage());
                logError(e.getMessage());
            } catch (NumberFormatException e) {
                String msg = "Invalid age input for user '" + username + "'.";
                System.out.println("Error: " + msg);
                logError(msg);
            }
        }

        if (currentUser == null) {
            System.out.println("No valid user registered. Exiting.");
            scanner.close();
            return;
        }

        // Phase: Ticket menu
        System.out.println("\n=== Ticketing System (logged in as: " + currentUser.getUsername() + ") ===");
        while (true) {
            System.out.println("\n1. Add Ticket\n2. List Tickets\n3. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.print("Enter ticket title: ");
                    String title = scanner.nextLine().trim();
                    try {
                        ticketService.addTicket(title, currentUser.getUsername());
                    } catch (InvalidTitleException e) {
                        System.out.println("Error: " + e.getMessage());
                        logError(e.getMessage());
                    }
                }
                case "2" -> ticketService.listTickets();
                case "3" -> {
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void logError(String message) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
            fw.write("[" + LocalDateTime.now() + "] ERROR: " + message + "\n");
        } catch (IOException e) {
            System.out.println("Failed to write to log: " + e.getMessage());
        }
    }
}
