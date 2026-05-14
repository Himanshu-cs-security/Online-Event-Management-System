package com.eventbooking.service;

import com.eventbooking.model.Booking;
import com.eventbooking.model.Event;
import com.eventbooking.repository.BookingRepository;
import com.eventbooking.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private EventRepository eventRepository;

    @Transactional
    public Booking createBooking(Long eventId, String fullName, String email,
                                  String phone, Integer numberOfTickets) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));

        if (!"ACTIVE".equals(event.getStatus())) {
            throw new RuntimeException("This event is not accepting bookings.");
        }

        int available = event.getTotalSeats() - event.getBookedSeats();
        if (numberOfTickets > available) {
            throw new RuntimeException("Only " + available + " seat(s) available.");
        }
        if (numberOfTickets < 1 || numberOfTickets > 10) {
            throw new RuntimeException("Ticket count must be between 1 and 10.");
        }

        // Reserve seats
        event.setBookedSeats(event.getBookedSeats() + numberOfTickets);
        eventRepository.save(event);

        // Create booking
        Booking booking = new Booking(event, fullName, email, phone, numberOfTickets);
        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByEmail(String email) {
        return bookingRepository.findByEmailOrderByBookedAtDesc(email);
    }

    public Optional<Booking> getBookingByReference(String ref) {
        return bookingRepository.findByBookingReference(ref);
    }

    public List<Booking> getBookingsByEvent(Long eventId) {
        return bookingRepository.findByEventIdOrderByBookedAtDesc(eventId);
    }

    @Transactional
    public boolean cancelBooking(String bookingReference) {
        return bookingRepository.findByBookingReference(bookingReference).map(booking -> {
            if ("CANCELLED".equals(booking.getStatus())) {
                throw new RuntimeException("Booking is already cancelled.");
            }
            booking.setStatus("CANCELLED");
            bookingRepository.save(booking);

            // Release seats
            Event event = booking.getEvent();
            event.setBookedSeats(Math.max(0, event.getBookedSeats() - booking.getNumberOfTickets()));
            eventRepository.save(event);
            return true;
        }).orElse(false);
    }
}
