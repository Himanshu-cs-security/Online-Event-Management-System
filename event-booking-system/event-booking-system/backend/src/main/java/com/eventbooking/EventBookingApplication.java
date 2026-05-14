package com.eventbooking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EventBookingApplication {
    public static void main(String[] args) {
        SpringApplication.run(EventBookingApplication.class, args);
        System.out.println("\n✅ Event Booking System is running!");
        System.out.println("📌 API Base URL : http://localhost:8080/api");
        System.out.println("🗄️  H2 Console  : http://localhost:8080/h2-console\n");
    }
}
