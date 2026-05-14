package com.eventbooking.config;

import com.eventbooking.model.Event;
import com.eventbooking.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private EventService eventService;

    @Override
    public void run(String... args) {
        if (eventService.getAllActiveEvents().isEmpty()) {
            seedEvents();
            System.out.println("✅ Sample events loaded.");
        }
    }

    private void seedEvents() {
        eventService.save(new Event(
            "Midnight Jazz Collective",
            "Music",
            "An immersive evening of smooth jazz featuring top artists from across the country. Experience the magic of live music in an intimate setting with world-class performers.",
            LocalDate.now().plusDays(13),
            LocalTime.of(20, 0),
            "Blue Note Hall",
            "Chandigarh",
            "🎷",
            1200.0,
            120,
            "Rhythm Productions"
        ));

        eventService.save(new Event(
            "AI & Future Tech Summit",
            "Tech",
            "Join industry leaders, researchers, and innovators for a full-day conference on the future of artificial intelligence, machine learning, and emerging technologies.",
            LocalDate.now().plusDays(15),
            LocalTime.of(10, 0),
            "Convention Centre",
            "Chandigarh",
            "🤖",
            2500.0,
            300,
            "TechIndia Events"
        ));

        Event artGala = new Event(
            "Modern Art Gala",
            "Art",
            "An exclusive evening celebrating contemporary art with works from 40+ artists. Wine, canapes, and an unforgettable gallery experience in the heart of the city.",
            LocalDate.now().plusDays(17),
            LocalTime.of(18, 30),
            "Gallery 7",
            "Chandigarh",
            "🎨",
            800.0,
            60,
            "ArtSpace Collective"
        );
        artGala.setBookedSeats(12);
        eventService.save(artGala);

        Event foodFest = new Event(
            "Street Food Festival",
            "Food",
            "A celebration of India's most beloved street foods all in one place! 80+ stalls, live cooking demos, and food competitions. Free entry — just bring your appetite.",
            LocalDate.now().plusDays(20),
            LocalTime.of(12, 0),
            "Sector 17 Plaza",
            "Chandigarh",
            "🍜",
            0.0,
            500,
            "Food Culture Society"
        );
        foodFest.setBookedSeats(210);
        eventService.save(foodFest);

        Event startup = new Event(
            "Startup Pitch Night",
            "Tech",
            "Watch 12 promising startups compete for funding in front of a panel of top investors. Network with founders, mentors, and potential co-founders.",
            LocalDate.now().plusDays(25),
            LocalTime.of(19, 0),
            "The Loft Coworking",
            "Mohali",
            "🚀",
            500.0,
            80,
            "Startup Punjab"
        );
        startup.setBookedSeats(67);
        eventService.save(startup);

        Event piano = new Event(
            "Classical Piano Evening",
            "Music",
            "An intimate recital by award-winning pianist Arjun Mehta featuring compositions by Chopin, Beethoven, and Indian classical ragas reimagined on the grand piano.",
            LocalDate.now().plusDays(33),
            LocalTime.of(19, 30),
            "Royal Theatre",
            "Chandigarh",
            "🎹",
            1800.0,
            150,
            "Classical Arts Foundation"
        );
        piano.setBookedSeats(150); // Sold out
        eventService.save(piano);

        eventService.save(new Event(
            "Yoga & Wellness Retreat",
            "Wellness",
            "A full-day wellness retreat with guided yoga sessions, meditation workshops, Ayurvedic nutrition talks, and nature walks. Refresh your mind, body, and spirit.",
            LocalDate.now().plusDays(10),
            LocalTime.of(7, 0),
            "Green Valley Resort",
            "Panchkula",
            "🧘",
            1500.0,
            50,
            "Wellness Tribe India"
        ));

        eventService.save(new Event(
            "Punjabi Folk Night",
            "Culture",
            "Celebrate the vibrant culture of Punjab with folk music, bhangra performances, traditional cuisine stalls, and craft exhibitions. A night of color and joy!",
            LocalDate.now().plusDays(22),
            LocalTime.of(17, 0),
            "Heritage Grounds",
            "Chandigarh",
            "🥁",
            600.0,
            400,
            "Cultural Heritage Trust"
        ));
    }
}
