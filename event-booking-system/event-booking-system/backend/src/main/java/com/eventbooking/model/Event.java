package com.eventbooking.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Event name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Category is required")
    private String category;

    @Column(length = 2000)
    private String description;

    @NotNull(message = "Event date is required")
    private LocalDate date;

    @NotNull(message = "Event time is required")
    private LocalTime time;

    @NotBlank(message = "Venue is required")
    private String venue;

    @NotBlank(message = "Location is required")
    private String location;

    private String imageUrl;

    private String icon;

    @NotNull
    @Min(value = 0, message = "Price cannot be negative")
    private Double price;

    @NotNull
    @Min(value = 1, message = "Total seats must be at least 1")
    private Integer totalSeats;

    @Min(value = 0)
    private Integer bookedSeats = 0;

    private String status = "ACTIVE"; // ACTIVE, CANCELLED, COMPLETED

    private String organizerName;
    private String organizerEmail;

    // Constructors
    public Event() {}

    public Event(String name, String category, String description,
                 LocalDate date, LocalTime time, String venue, String location,
                 String icon, Double price, Integer totalSeats, String organizerName) {
        this.name = name;
        this.category = category;
        this.description = description;
        this.date = date;
        this.time = time;
        this.venue = venue;
        this.location = location;
        this.icon = icon;
        this.price = price;
        this.totalSeats = totalSeats;
        this.bookedSeats = 0;
        this.status = "ACTIVE";
        this.organizerName = organizerName;
    }

    // Derived helpers
    public int getAvailableSeats() {
        return totalSeats - bookedSeats;
    }

    public String getAvailabilityStatus() {
        int available = getAvailableSeats();
        if (available == 0) return "SOLD_OUT";
        if (available <= 15) return "LIMITED";
        return "AVAILABLE";
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getTotalSeats() { return totalSeats; }
    public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }

    public Integer getBookedSeats() { return bookedSeats; }
    public void setBookedSeats(Integer bookedSeats) { this.bookedSeats = bookedSeats; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getOrganizerName() { return organizerName; }
    public void setOrganizerName(String organizerName) { this.organizerName = organizerName; }

    public String getOrganizerEmail() { return organizerEmail; }
    public void setOrganizerEmail(String organizerEmail) { this.organizerEmail = organizerEmail; }
}
