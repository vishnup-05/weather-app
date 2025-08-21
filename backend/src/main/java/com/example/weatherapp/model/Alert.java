package com.example.weatherapp.model;

import lombok.Data;

@Data
public class Alert {
    private String sender_name;
    private String event;
    private long start;
    private long end;
    private String description;
}
