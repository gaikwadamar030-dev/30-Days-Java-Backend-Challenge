package com.amar.challenge.day07;

public class TicketBooking {
    private int availableTickets = 10;
    public synchronized void bookTicket(String customer, int tickets) {
        System.out.println(customer + " requested " + tickets + " tickets.");
        if (tickets > 0 && tickets <= availableTickets) {
            availableTickets -= tickets;
            System.out.println(customer + ": Booking Successful!");
            System.out.println("Remaining Tickets: " + availableTickets);
        } else {
            System.out.println(customer + ": Booking Failed!");
        }
        System.out.println("------------------------");
    }
    public synchronized int getAvailableTickets() { return availableTickets; }
}
