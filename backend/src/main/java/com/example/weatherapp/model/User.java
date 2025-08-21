package com.example.weatherapp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password; // This will be stored as a hashed password

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_favorite_locations", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "location")
    private Set<String> favoriteLocations = new HashSet<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Unit temperatureUnit = Unit.CELSIUS; // Default to Celsius

    @Column(nullable = false)
    private String windSpeedUnit = "m/s"; // Default to meters per second
}
