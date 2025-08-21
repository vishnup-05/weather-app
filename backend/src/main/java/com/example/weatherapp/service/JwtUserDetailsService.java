package com.example.weatherapp.service;

import com.example.weatherapp.model.User;
import com.example.weatherapp.model.Unit;
import com.example.weatherapp.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Set;

@Service
public class JwtUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public JwtUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
        return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(),
                new ArrayList<>());
    }

    @Transactional
    public void addFavoriteLocation(String username, String location) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
        user.getFavoriteLocations().add(location);
        userRepository.save(user);
    }

    @Transactional
    public void removeFavoriteLocation(String username, String location) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
        user.getFavoriteLocations().remove(location);
        userRepository.save(user);
    }

    public Set<String> getFavoriteLocations(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
        return user.getFavoriteLocations();
    }

    @Transactional
    public void updateTemperatureUnit(String username, Unit unit) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
        user.setTemperatureUnit(unit);
        userRepository.save(user);
    }

    @Transactional
    public void updateWindSpeedUnit(String username, String unit) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
        user.setWindSpeedUnit(unit);
        userRepository.save(user);
    }

    public Unit getTemperatureUnit(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
        return user.getTemperatureUnit();
    }

    public String getWindSpeedUnit(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
        return user.getWindSpeedUnit();
    }
}
