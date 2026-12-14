package com.amar.challenge.day07;

public class BookingThread extends Thread {
    private final TicketBooking booking;
    private final int tickets;
    public BookingThread(TicketBooking booking, String customer, int tickets) {
        super(customer);
        this.booking = booking;
        this.tickets = tickets;
    }
    @Override public void run() { booking.bookTicket(getName(), tickets); }
}
