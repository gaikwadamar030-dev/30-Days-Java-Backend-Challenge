package com.amar.challenge.day07;

public class TicketBookingApp {
    public static void run() {
        System.out.println("========================");
        System.out.println(" TICKET BOOKING SYSTEM ");
        System.out.println("========================");
        TicketBooking booking = new TicketBooking();
        BookingThread t1 = new BookingThread(booking, "Amar", 4);
        BookingThread t2 = new BookingThread(booking, "Rahul", 3);
        BookingThread t3 = new BookingThread(booking, "Priya", 5);
        t1.start(); t2.start(); t3.start();
        try {
            t1.join(); t2.join(); t3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Booking interrupted.");
            return;
        }
        System.out.println("Final Available Tickets: " + booking.getAvailableTickets());
        System.out.println("Booking Process Completed.");
    }
    public static void main(String[] args) { run(); }
}
