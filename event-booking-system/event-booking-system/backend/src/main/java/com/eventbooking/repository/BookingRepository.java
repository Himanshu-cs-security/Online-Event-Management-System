package com.eventbooking.repository;

import com.eventbooking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByEmailOrderByBookedAtDesc(String email);

    Optional<Booking> findByBookingReference(String bookingReference);

    List<Booking> findByEventIdOrderByBookedAtDesc(Long eventId);

    boolean existsByBookingReference(String bookingReference);

    long countByEventId(Long eventId);
}
