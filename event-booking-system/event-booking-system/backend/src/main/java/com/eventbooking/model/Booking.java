package com.eventbooking.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String bookingReference;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @NotBlank(message = "Full name is required")
    private String fullName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone number is required")
    private String phone;

    @NotNull
    @Min(value = 1, message = "At least 1 ticket is required")
    @Max(value = 10, message = "Maximum 10 tickets per booking")
    private Integer numberOfTickets;

    private Double totalAmount;

    private String status = "CONFIRMED"; // CONFIRMED, CANCELLED

    private LocalDateTime bookedAt;

    @PrePersist
    protected void onCreate() {
        bookedAt = LocalDateTime.now();
        if (bookingReference == null) {
            bookingReference = generateReference();
        }
        if (event != null && numberOfTickets != null) {
            totalAmount = event.getPrice() * numberOfTickets;
        }
    }

    private String generateReference() {
        return "EVT-" + System.currentTimeMillis() % 1000000 +
               "-" + (int)(Math.random() * 9000 + 1000);
    }

    // Constructors
    public Booking() {}

    public Booking(Event event, String fullName, String email, String phone, Integer numberOfTickets) {
        this.event = event;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.numberOfTickets = numberOfTickets;
        this.totalAmount = event.getPrice() * numberOfTickets;
        this.status = "CONFIRMED";
        this.bookingReference = generateReference();
        this.bookedAt = LocalDateTime.now();
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBookingReference() { return bookingReference; }
    public void setBookingReference(String bookingReference) { this.bookingReference = bookingReference; }

    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Integer getNumberOfTickets() { return numberOfTickets; }
    public void setNumberOfTickets(Integer numberOfTickets) { this.numberOfTickets = numberOfTickets; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getBookedAt() { return bookedAt; }
    public void setBookedAt(LocalDateTime bookedAt) { this.bookedAt = bookedAt; }
}
