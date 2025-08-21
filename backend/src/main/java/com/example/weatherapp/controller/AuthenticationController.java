package com.example.weatherapp.controller;

import com.example.weatherapp.model.User;
import com.example.weatherapp.model.Unit;
import com.example.weatherapp.repository.UserRepository;
import com.example.weatherapp.service.JwtUserDetailsService;
import com.example.weatherapp.util.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@RestController
public class AuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final JwtUserDetailsService userDetailsService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationController(AuthenticationManager authenticationManager, JwtUtil jwtUtil,
                                    JwtUserDetailsService userDetailsService, UserRepository userRepository,
                                    PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/authenticate")
    public ResponseEntity<?> createAuthenticationToken(@RequestBody User authenticationRequest) throws Exception {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    authenticationRequest.getUsername(), authenticationRequest.getPassword()));
        } catch (DisabledException e) {
            throw new Exception("USER_DISABLED", e);
        } catch (BadCredentialsException e) {
            throw new Exception("INVALID_CREDENTIALS", e);
        }

        final UserDetails userDetails = userDetailsService.loadUserByUsername(authenticationRequest.getUsername());
        final String jwt = jwtUtil.generateToken(userDetails);

        Map<String, String> response = new HashMap<>();
        response.put("token", jwt);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<?> saveUser(@RequestBody User user) throws Exception {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new Exception("User with username " + user.getUsername() + " already exists.");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/users/favorite-locations")
    public ResponseEntity<?> addFavoriteLocation(Principal principal, @RequestBody Map<String, String> payload) {
        String username = principal.getName();
        String location = payload.get("location");
        userDetailsService.addFavoriteLocation(username, location);
        return ResponseEntity.ok("Favorite location added successfully.");
    }

    @DeleteMapping("/users/favorite-locations")
    public ResponseEntity<?> removeFavoriteLocation(Principal principal, @RequestBody Map<String, String> payload) {
        String username = principal.getName();
        String location = payload.get("location");
        userDetailsService.removeFavoriteLocation(username, location);
        return ResponseEntity.ok("Favorite location removed successfully.");
    }

    @GetMapping("/users/favorite-locations")
    public ResponseEntity<Set<String>> getFavoriteLocations(Principal principal) {
        String username = principal.getName();
        Set<String> favoriteLocations = userDetailsService.getFavoriteLocations(username);
        return ResponseEntity.ok(favoriteLocations);
    }

    @PutMapping("/users/preferences/temperature-unit")
    public ResponseEntity<?> updateTemperatureUnit(Principal principal, @RequestBody Map<String, String> payload) {
        String username = principal.getName();
        Unit unit = Unit.valueOf(payload.get("unit").toUpperCase());
        userDetailsService.updateTemperatureUnit(username, unit);
        return ResponseEntity.ok("Temperature unit updated successfully.");
    }

    @PutMapping("/users/preferences/wind-speed-unit")
    public ResponseEntity<?> updateWindSpeedUnit(Principal principal, @RequestBody Map<String, String> payload) {
        String username = principal.getName();
        String unit = payload.get("unit");
        userDetailsService.updateWindSpeedUnit(username, unit);
        return ResponseEntity.ok("Wind speed unit updated successfully.");
    }

    @GetMapping("/users/preferences/temperature-unit")
    public ResponseEntity<Unit> getTemperatureUnit(Principal principal) {
        String username = principal.getName();
        Unit unit = userDetailsService.getTemperatureUnit(username);
        return ResponseEntity.ok(unit);
    }

    @GetMapping("/users/preferences/wind-speed-unit")
    public ResponseEntity<String> getWindSpeedUnit(Principal principal) {
        String username = principal.getName();
        String unit = userDetailsService.getWindSpeedUnit(username);
        return ResponseEntity.ok(unit);
    }
}
