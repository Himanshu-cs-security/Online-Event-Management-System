package com.eventbooking.repository;

import com.eventbooking.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByStatusOrderByDateAsc(String status);

    List<Event> findByCategoryAndStatusOrderByDateAsc(String category, String status);

    @Query("SELECT e FROM Event e WHERE e.status = 'ACTIVE' AND " +
           "(LOWER(e.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(e.venue) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(e.location) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(e.category) LIKE LOWER(CONCAT('%', :query, '%'))) " +
           "ORDER BY e.date ASC")
    List<Event> searchEvents(@Param("query") String query);

    @Query("SELECT e FROM Event e WHERE e.status = 'ACTIVE' AND " +
           "(:category IS NULL OR e.category = :category) AND " +
           "(:query IS NULL OR LOWER(e.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(e.venue) LIKE LOWER(CONCAT('%', :query, '%'))) " +
           "ORDER BY e.date ASC")
    List<Event> filterEvents(@Param("category") String category, @Param("query") String query);

    List<Event> findByDateBetweenAndStatusOrderByDateAsc(LocalDate start, LocalDate end, String status);

    @Query("SELECT DISTINCT e.category FROM Event e WHERE e.status = 'ACTIVE' ORDER BY e.category")
    List<String> findAllCategories();
}
