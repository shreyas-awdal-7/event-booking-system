package com.eventbooking.config;

import com.eventbooking.entity.Event;
import com.eventbooking.entity.Role;
import com.eventbooking.entity.User;
import com.eventbooking.repository.EventRepository;
import com.eventbooking.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
// Runs before the web server starts, so the first request already sees the events
public class DataSeeder implements SmartInitializingSingleton {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final UserRepository userRepository;
    private final EventRepository eventRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed.enabled:true}")
    private boolean seedEnabled;

    public DataSeeder(UserRepository userRepository, EventRepository eventRepository,
                      PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.eventRepository = eventRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void afterSingletonsInstantiated() {
        if (!seedEnabled) return;

        createUser("Admin", "admin@eventbooking.com", "admin123", Role.ADMIN);
        createUser("Demo User", "demo@eventbooking.com", "demo123", Role.USER);

        if (eventRepository.count() == 0) {
            eventRepository.saveAll(upcomingEvents());
            log.info("Seeded sample events");
        }
    }

    // Names, dates and venues come from public listings. Prices and seat counts are demo values.
    private List<Event> upcomingEvents() {
        LocalDateTime now = LocalDateTime.now();
        List<Event> events = new ArrayList<>(List.of(
            event("Vijay Hazare Trophy: Haryana vs Mumbai", "Sports", "Bengaluru", LocalDateTime.parse("2026-12-29T09:00"), "199", 300,
                    "Domestic one-day cricket, Elite group match.",
                    "https://images.unsplash.com/photo-1624526267942-ab0ff8a3e972?w=800"),
            event("HOME Festival", "Music", "Vagator, Goa", LocalDateTime.parse("2026-12-29T18:00"), "3999", 250,
                    "Two-day festival with Arijit Singh, Karan Aujla, King, Jasleen Royal and more. Check the organiser for timings.",
                    "https://images.unsplash.com/photo-1470229722913-7c0e2dbbafd3?w=800"),
            event("Anjunadeep Open Air Goa", "Music", "Thalassa, Ashwem, Goa", LocalDateTime.parse("2026-12-31T16:00"), "2999", 200,
                    "New Year's Eve beach party with Romain Garcia, Lawrence Hart and Quivver.",
                    "https://images.unsplash.com/photo-1514525253161-7a46d19cd819?w=800"),
            event("No Plans Club: New Year Stand-up", "Comedy", "Laugh and Vibe Club, Pune", LocalDateTime.parse("2026-12-31T20:45"), "199", 80,
                    "Four stand-up comedians on having no New Year's plans.",
                    "https://images.unsplash.com/photo-1527224857830-43a7acc85260?w=800"),
            event("Halwa by Amit Tandon", "Comedy", "Backspace, Pune", LocalDateTime.parse("2027-01-01T20:00"), "499", 120,
                    "Stand-up comedy show on the first evening of the year.",
                    "https://images.unsplash.com/photo-1516280440614-37939bbacd81?w=800"),
            event("India vs Zimbabwe, 1st ODI", "Sports", "Eden Gardens, Kolkata", LocalDateTime.parse("2027-01-03T14:00"), "999", 500,
                    "First match of the three-match ODI series.",
                    "https://images.unsplash.com/photo-1540747913346-19e32dc3e97e?w=800"),
            event("India vs Zimbabwe, 2nd ODI", "Sports", "Rajiv Gandhi International Stadium, Hyderabad", LocalDateTime.parse("2027-01-06T14:00"), "999", 500,
                    "Second match of the three-match ODI series.",
                    "https://images.unsplash.com/photo-1531415074968-036ba1b575da?w=800"),
            event("Samay Raina Live", "Comedy", "Jawaharlal Nehru Memorial Hall, Pune", LocalDateTime.parse("2027-01-08T20:00"), "999", 150,
                    "Live stand-up comedy show.",
                    "https://images.unsplash.com/photo-1585699324551-f6c309eedeca?w=800"),
            event("India vs Zimbabwe, 3rd ODI", "Sports", "Wankhede Stadium, Mumbai", LocalDateTime.parse("2027-01-09T14:00"), "1299", 500,
                    "Final match of the three-match ODI series.",
                    "https://images.unsplash.com/photo-1540747913346-19e32dc3e97e?w=800"),
            event("Satinder Sartaaj Live", "Music", "MMRDA Grounds, Mumbai", LocalDateTime.parse("2027-01-17T19:00"), "1499", 300,
                    "An evening of Punjabi music and poetry.",
                    "https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=800"),
            event("India vs Australia, 1st Test", "Sports", "Nagpur", LocalDateTime.parse("2027-01-21T09:30"), "799", 500,
                    "Opening Test of the Border-Gavaskar Trophy, 21 to 25 January.",
                    "https://images.unsplash.com/photo-1624526267942-ab0ff8a3e972?w=800"),
            event("Lollapalooza India", "Music", "Mahalaxmi Race Course, Mumbai", LocalDateTime.parse("2027-01-23T12:00"), "6999", 400,
                    "Two-day festival with Olivia Dean, Limp Bizkit, KATSEYE and Fontaines D.C.",
                    "https://images.unsplash.com/photo-1533174072545-7a4b6ad7a6c3?w=800"),
            event("Gorillaz: The Mountain Tour", "Music", "Jio World Garden, Mumbai", LocalDateTime.parse("2027-01-27T18:00"), "4999", 300,
                    "First India tour by the virtual band.",
                    "https://images.unsplash.com/photo-1492684223066-81342ee5ff30?w=800"),
            event("Foo Fighters", "Music", "Bengaluru Live, Bengaluru", LocalDateTime.parse("2027-01-29T15:00"), "5999", 300,
                    "First India concert by the American rock band.",
                    "https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=800")
        ));
        events.removeIf(e -> e.getEventDate().isBefore(now));

        // Keep the home page filled once the dated events are over
        if (events.size() < 6) {
            LocalDateTime evening = now.withHour(18).withMinute(0).withSecond(0).withNano(0);
            events.addAll(List.of(
                event("Open Mic Night", "Comedy", "Koregaon Park, Pune", evening.plusDays(5), "199", 80,
                        "New comedians try out their best material.",
                        "https://images.unsplash.com/photo-1516280440614-37939bbacd81?w=800"),
                event("Indie Music Evening", "Music", "Baner, Pune", evening.plusDays(8), "499", 150,
                        "Live sets by local bands.",
                        "https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=800"),
                event("Sunday Cricket League", "Sports", "Deccan Gymkhana, Pune", evening.plusDays(10), "99", 200,
                        "Friendly league match between city clubs.",
                        "https://images.unsplash.com/photo-1531415074968-036ba1b575da?w=800"),
                event("Full-Stack Workshop", "Workshop", "Online", evening.plusDays(14), "0", 50,
                        "Build and deploy a Spring Boot and React app.",
                        "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=800")
            ));
        }
        return events;
    }

    private void createUser(String name, String email, String password, Role role) {
        if (userRepository.existsByEmail(email)) return;
        userRepository.save(User.builder()
                .name(name)
                .email(email)
                .password(passwordEncoder.encode(password))
                .role(role)
                .build());
        log.info("Created {} user: {}", role, email);
    }

    private Event event(String title, String category, String venue, LocalDateTime date,
                        String price, int seats, String description, String imageUrl) {
        return Event.builder()
                .title(title)
                .category(category)
                .venue(venue)
                .eventDate(date)
                .price(new BigDecimal(price))
                .totalSeats(seats)
                .availableSeats(seats)
                .description(description)
                .imageUrl(imageUrl)
                .build();
    }
}
