package com.eventbooking.controller;

import com.eventbooking.model.Booking;
import com.eventbooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // POST /api/bookings — create a new booking
    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody Map<String, Object> payload) {
        try {
            Long eventId          = Long.parseLong(payload.get("eventId").toString());
            String fullName       = payload.get("fullName").toString();
            String email          = payload.get("email").toString();
            String phone          = payload.get("phone").toString();
            Integer tickets       = Integer.parseInt(payload.get("numberOfTickets").toString());

            Booking booking = bookingService.createBooking(eventId, fullName, email, phone, tickets);
            return ResponseEntity.status(HttpStatus.CREATED).body(booking);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Unexpected error: " + e.getMessage()));
        }
    }

    // GET /api/bookings/my?email=user@example.com
    @GetMapping("/my")
    public ResponseEntity<?> getMyBookings(@RequestParam String email) {
        if (email == null || email.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email is required."));
        }
        List<Booking> bookings = bookingService.getBookingsByEmail(email);
        return ResponseEntity.ok(bookings);
    }

    // GET /api/bookings/{reference}
    @GetMapping("/{reference}")
    public ResponseEntity<?> getBookingByReference(@PathVariable String reference) {
        return bookingService.getBookingByReference(reference)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/bookings/event/{eventId}
    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<Booking>> getBookingsByEvent(@PathVariable Long eventId) {
        return ResponseEntity.ok(bookingService.getBookingsByEvent(eventId));
    }

    // DELETE /api/bookings/{reference}/cancel
    @DeleteMapping("/{reference}/cancel")
    public ResponseEntity<?> cancelBooking(@PathVariable String reference) {
        try {
            if (bookingService.cancelBooking(reference)) {
                return ResponseEntity.ok(Map.of("message", "Booking cancelled successfully."));
            }
            return ResponseEntity.notFound().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
