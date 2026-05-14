package com.eventbooking.service;

import com.eventbooking.model.Event;
import com.eventbooking.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    public List<Event> getAllActiveEvents() {
        return eventRepository.findByStatusOrderByDateAsc("ACTIVE");
    }

    public Optional<Event> getEventById(Long id) {
        return eventRepository.findById(id);
    }

    public List<Event> getEventsByCategory(String category) {
        return eventRepository.findByCategoryAndStatusOrderByDateAsc(category, "ACTIVE");
    }

    public List<Event> searchEvents(String query) {
        return eventRepository.searchEvents(query);
    }

    public List<Event> filterEvents(String category, String query) {
        String cat = (category != null && category.isBlank()) ? null : category;
        String q   = (query    != null && query.isBlank())    ? null : query;
        if (cat == null && q == null) return getAllActiveEvents();
        return eventRepository.filterEvents(cat, q);
    }

    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    public Optional<Event> updateEvent(Long id, Event updated) {
        return eventRepository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setCategory(updated.getCategory());
            existing.setDescription(updated.getDescription());
            existing.setDate(updated.getDate());
            existing.setTime(updated.getTime());
            existing.setVenue(updated.getVenue());
            existing.setLocation(updated.getLocation());
            existing.setIcon(updated.getIcon());
            existing.setPrice(updated.getPrice());
            existing.setTotalSeats(updated.getTotalSeats());
            existing.setOrganizerName(updated.getOrganizerName());
            existing.setOrganizerEmail(updated.getOrganizerEmail());
            return eventRepository.save(existing);
        });
    }

    public boolean deleteEvent(Long id) {
        return eventRepository.findById(id).map(e -> {
            e.setStatus("CANCELLED");
            eventRepository.save(e);
            return true;
        }).orElse(false);
    }

    public List<String> getAllCategories() {
        return eventRepository.findAllCategories();
    }

    public Event save(Event event) {
        return eventRepository.save(event);
    }
}
