package com.example.monitoring_demo.model;

public record Order(
    Long id,
    String productName,
    int quantity
) {}