
package com.travelbooking.cli;

import com.travelbooking.model.*;
import com.travelbooking.service.BookingService;


import java.time.LocalDate;
import java.util.Scanner;

public class ConsoleMenu {

    private final BookingService bookingService = new BookingService();

    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                System.out.println("\n=== TRAVEL BOOKING SYSTEM ===");
                System.out.println("1. View system information");
                System.out.println("2. Create a booking");
                System.out.println("3. Add an item to a booking");
                System.out.println("4. Find a booking");
                System.out.println("5. Confirm a booking");
                System.out.println("6. Cancel a booking");
                System.out.println("7. View total bookings");
                System.out.println("0. Exit");
                System.out.print("Choose: ");

                String choice = scanner.nextLine().trim();

                try {
                    switch (choice) {
                        case "1" ->
                           System.out.println("Manage flights, hotels, passengers and bookings through the domain services.");

                        case "2" -> {
                            System.out.print("Booking reference: ");
                            String reference = scanner.nextLine().trim();

                            System.out.print("Passenger ID: ");
                            String id = scanner.nextLine().trim();

                            System.out.print("First name: ");
                            String first = scanner.nextLine().trim();

                            System.out.print("Last name: ");
                            String last = scanner.nextLine().trim();

                            System.out.print("Date of birth (YYYY-MM-DD): ");
                            LocalDate birth = LocalDate.parse(scanner.nextLine().trim());

                            System.out.print("Email: ");
                            String email = scanner.nextLine().trim();

                            System.out.print("Phone: ");
                            String phone = scanner.nextLine().trim();

                            Passenger passenger = new Passenger(
                                id, first, last, birth,
                                new ContactInfo(email, phone)
                            );

                            Booking booking = new Booking(reference, passenger);
                            bookingService.create(booking);

                            System.out.println("Booking created successfully.");
                        }

                        case "3" -> {
                            System.out.print("Booking reference: ");
                            String reference = scanner.nextLine().trim();

                            System.out.print("Item description: ");
                            String item = scanner.nextLine().trim();

                            bookingService.find(reference).addItem(item);

                            System.out.println("Item added successfully.");
                        }

                        case "4" -> {
                            System.out.print("Booking reference: ");
                            String reference = scanner.nextLine().trim();

                            Booking booking = bookingService.find(reference);

                            System.out.println("Reference: " + reference);
                            System.out.println("Status: " + booking.getStatus());
                            System.out.println("Passengers: " + booking.passengerCount());
                        }

                        case "5" -> {
                            System.out.print("Booking reference: ");
                            String reference = scanner.nextLine().trim();

                            bookingService.confirm(reference);

                            System.out.println("Booking confirmed.");
                        }

                        case "6" -> {
                            System.out.print("Booking reference: ");
                            String reference = scanner.nextLine().trim();

                            bookingService.cancel(reference);

                            System.out.println("Booking cancelled.");
                        }

                        case "7" ->
                            System.out.println("Total bookings: " + bookingService.count());

                        case "0" -> {
                            running = false;
                            System.out.println("Thank you for using Travel Booking System.");
                        }

                        default ->
                            System.out.println("Invalid option. Try again.");
                    }
                } catch (RuntimeException e) {
                    System.out.println("Operation failed: " + e.getMessage());
                }
            }
        }
    }
}
