package com.example.marriagehall.controller;

import com.example.marriagehall.entity.MarriageHall;
import com.example.marriagehall.repository.MarriageHallVenueRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/venues")
public class VenueController {

    private final MarriageHallVenueRepository venueRepository;

    public VenueController(MarriageHallVenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }

    // 1. Get All Venues
    @GetMapping
    public ResponseEntity<List<MarriageHall>> getAllVenues() {
        return ResponseEntity.ok(venueRepository.findAll());
    }

    // 2. Get Venue by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getVenueById(@PathVariable Integer id) {
        return venueRepository.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Venue not found with ID: " + id)));
    }

    // 3. Add New Venue (Admin)
    @PostMapping
    public ResponseEntity<?> addVenue(@RequestBody MarriageHall venue) {
        String validationError = validateVenue(venue);
        if (validationError != null) {
            return ResponseEntity.badRequest().body(Map.of("error", validationError));
        }

        if (venueRepository.existsByHallNameIgnoreCase(venue.getHallName().trim())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "A venue with this hall name already exists."));
        }

        venue.setId(null);
        venue.setHallName(venue.getHallName().trim());
        venue.setCity(venue.getCity().trim());
        venue.setAddress(venue.getAddress().trim());
        if (venue.getRating() == null) venue.setRating(4.5);

        MarriageHall saved = venueRepository.save(venue);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // 4. Update Venue (Admin)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateVenue(@PathVariable Integer id, @RequestBody MarriageHall updated) {
        String validationError = validateVenue(updated);
        if (validationError != null) {
            return ResponseEntity.badRequest().body(Map.of("error", validationError));
        }

        return venueRepository.findById(id).<ResponseEntity<?>>map(existing -> {
            existing.setHallName(updated.getHallName().trim());
            existing.setCity(updated.getCity().trim());
            existing.setAddress(updated.getAddress().trim());
            existing.setHallCapacity(updated.getHallCapacity());
            existing.setRentAmount(updated.getRentAmount());
            existing.setRating(updated.getRating() != null ? updated.getRating() : 4.5);
            existing.setTimeSlots(updated.getTimeSlots());
            existing.setImage(updated.getImage());
            existing.setDescription(updated.getDescription());
            existing.setFeatures(updated.getFeatures());
            return ResponseEntity.ok(venueRepository.save(existing));
        }).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Venue not found with ID: " + id)));
    }

    // 5. Delete Venue (Admin)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteVenue(@PathVariable Integer id) {
        if (!venueRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Venue not found with ID: " + id));
        }
        venueRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private String validateVenue(MarriageHall v) {
        if (v.getHallName() == null || !v.getHallName().trim().matches("^[A-Za-z\\s&'.-]{5,100}$")) {
            return "Hall name must be at least 5 characters and contain no numbers.";
        }
        if (v.getCity() == null || !v.getCity().trim().matches("^[A-Za-z\\s]{4,60}$")) {
            return "City must be at least 4 characters and contain only letters.";
        }
        if (v.getAddress() == null || v.getAddress().trim().length() < 5) {
            return "Full address must be at least 5 characters.";
        }
        if (v.getHallCapacity() == null || v.getHallCapacity() <= 50) {
            return "Hall capacity must be greater than 50.";
        }
        if (v.getRentAmount() == null || v.getRentAmount().compareTo(BigDecimal.ZERO) <= 0) {
            return "Rent amount must be greater than 0.";
        }
        if (v.getRating() == null || v.getRating() < 1.0 || v.getRating() > 5.0) {
            return "Rating must be between 1.0 and 5.0.";
        }
        if (v.getTimeSlots() == null || v.getTimeSlots().trim().length() < 5) {
            return "Time slots must be at least 5 characters.";
        }
        if (v.getDescription() == null || v.getDescription().trim().length() < 15) {
            return "Description must be at least 15 characters.";
        }
        if (v.getFeatures() == null || v.getFeatures().trim().split(",").length < 2) {
            return "Please enter at least 2 comma-separated Indian wedding features.";
        }
        return null;
    }
}