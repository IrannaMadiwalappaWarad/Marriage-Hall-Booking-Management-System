package com.example.marriagehall.config;

import com.example.marriagehall.entity.MarriageHall;
import com.example.marriagehall.entity.User;
import com.example.marriagehall.repository.MarriageHallVenueRepository;
import com.example.marriagehall.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final MarriageHallVenueRepository venueRepository;

    public DataInitializer(UserRepository userRepository, MarriageHallVenueRepository venueRepository) {
        this.userRepository = userRepository;
        this.venueRepository = venueRepository;
    }

    @Override
    public void run(String... args) {
        // 1. Seed Default Admin
        if (!userRepository.existsByUsernameIgnoreCase("admin")) {
            userRepository.save(new User(null, "Administrator", "admin", "admin123", "ADMIN"));
        }

        // 2. Seed Default Indian Marriage Halls (only if table is empty)
        if (venueRepository.count() == 0) {
            List<MarriageHall> defaultVenues = List.of(
                new MarriageHall(
                    null, "Royal Palace Hall", "Bengaluru", "MG Road, Indiranagar, Bengaluru",
                    500, new BigDecimal("85000.00"), 4.8, "Full Day (6:00 AM - 11:00 PM)",
                    "https://images.unsplash.com/photo-1519167758481-83f550bb49b3?auto=format&fit=crop&w=900&q=80",
                    "Grand heritage banquet hall designed for traditional South & North Indian weddings with a royal chandelier stage and spacious dining hall.",
                    "Traditional Mandap & Muhurtham Stage, Centralized AC Banquet & Dining Hall, Separate Veg & Jain Kitchen Area, 4 Luxury AC Bridal & Groom Suites, Valet Parking for 150+ Cars, 100% DG Power Backup & Sound System"
                ),
                new MarriageHall(
                    null, "Sri Venkateshwara Kalyana Mantapa", "Mangaluru", "Bejai Main Road, Mangaluru",
                    650, new BigDecimal("65000.00"), 4.7, "Full Day (5:30 AM - 10:30 PM)",
                    "https://images.unsplash.com/photo-1511795409834-ef04bbd61622?auto=format&fit=crop&w=900&q=80",
                    "Auspicious traditional Kalyana Mantapa featuring Vastu-compliant Mandapam, dedicated banana-leaf dining hall, and ample guest rooms.",
                    "Vastu-Compliant Muhurtham Mandapam, Dedicated Banana-Leaf Dining Hall (300/batch), 6 Guest Rooms + Bridal Changing Suite, Nadaswaram & Live Music Stage Setup, Pure Veg Traditional Catering Kitchen, Covered Parking for 120 Vehicles"
                ),
                new MarriageHall(
                    null, "Grand Lotus Convention Centre", "Mysuru", "Ring Road, Vijayanagar, Mysuru",
                    1000, new BigDecimal("120000.00"), 4.9, "Full Day + Sangeet Night (7:00 AM - 11:30 PM)",
                    "https://images.unsplash.com/photo-1464366400600-7168b8af9bc3?auto=format&fit=crop&w=900&q=80",
                    "Luxury mega convention hall ideal for grand Indian weddings, receptions, Sangeet nights, and Haldi lawn celebrations.",
                    "Open Lawn for Haldi Mehendi & Baraat, Grand AC Reception Hall (1000 Guests), DJ Stage Lighting & LED Wall Ready, 8 AC Family Suites with Attached Bath, Multi-Cuisine & Regional Catering Support, Valet Parking for 300+ Cars & Buses"
                ),
                new MarriageHall(
                    null, "Shree Sai Heritage Banquet", "Hubballi", "Vidyanagar Main Road, Hubballi",
                    350, new BigDecimal("45000.00"), 4.5, "Full Day (6:00 AM - 10:00 PM)",
                    "https://images.unsplash.com/photo-1505236858219-8359eb29e329?auto=format&fit=crop&w=900&q=80",
                    "Elegant budget-friendly wedding venue tailored for intimate ceremonies, engagements, and family receptions.",
                    "Decorated Wedding & Engagement Stage, Fully Air-Conditioned Main Hall, 2 AC Bridal & Groom Rooms, Hygienic Kitchen & Buffet Counters, Parking for 80 Vehicles, Backup Generator & PA Audio System"
                ),
                new MarriageHall(
                    null, "Emerald Gardens & Mandap", "Belagavi", "Tilakwadi, Belagavi",
                    800, new BigDecimal("95000.00"), 4.8, "Full Day (6:00 AM - 11:00 PM)",
                    "https://images.unsplash.com/photo-1520854221256-17451cc331bf?auto=format&fit=crop&w=900&q=80",
                    "Lush landscaped wedding lawn paired with a pillarless AC banquet hall, perfect for royal Baraat processions and evening receptions.",
                    "Grand Baraat Entryway & Outdoor Lawn, Pillarless AC Banquet Hall, Dedicated Phera & Havan Ventilation Setup, 6 Luxury AC Rooms for Family Stay, Dedicated Catering & Live Chaat Counters, Valet Parking for 200+ Vehicles"
                )
            );
            venueRepository.saveAll(defaultVenues);
        }
    }
}