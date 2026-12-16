package com.example.monitoring_demo.service;

import com.example.monitoring_demo.model.Order;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.Timer;
import io.micrometer.core.instrument.MeterRegistry;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final List<Order> orders =
            new CopyOnWriteArrayList<>();

    private final AtomicLong idGenerator =
            new AtomicLong(0);

    private final Counter orderCounter;
    private final Timer orderTimer;

    public OrderService(MeterRegistry registry) {

        // Counter
        orderCounter = Counter.builder("orders.created")
                .description("Total orders created")
                .register(registry);

        // Gauge
        Gauge.builder("orders.active", orders, List::size)
                .description("Current stored orders")
                .register(registry);

        // Timer
        orderTimer = Timer.builder("orders.processing")
                .description("Order processing duration")
                .publishPercentileHistogram()
                .register(registry);
    }

    public List<Order> getAllOrders() {
        return List.copyOf(orders);
    }

    public Order createOrder(
            String productName, int quantity) {

        return orderTimer.record(() -> {

            Order order = new Order(
                    idGenerator.incrementAndGet(),
                    productName,
                    quantity
            );

            orders.add(order);

            orderCounter.increment();

            return order;
        });
    }

    public boolean deleteOrder(Long id) {
        return orders.removeIf(
                order -> order.id().equals(id)
        );
    }
}