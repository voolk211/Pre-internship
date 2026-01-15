package org.example.SalesAndCustomerAnalysis;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class OrderMetrics {

    public static List<String> listOfUniqueCities(List<Order> orders) {
        Stream<Order> stream = orders.stream();
        List<String> cities =
                stream.map(order -> {
                            return order.getCustomer().getCity();
                        })
                        .distinct()
                        .toList();
        return cities;
    }

    public static Double totalIncome(List<Order> orders) {
        Double totalIncome = orders.stream()
                .filter(order -> {
                    return (order.getStatus() == OrderStatus.DELIVERED);
                })
                .flatMap(order -> {
                    return order.getItems().stream();
                })
                .mapToDouble(OrderItem::getTotalPrice)
                .sum();
        return totalIncome;
    }

    public static String mostPopularProductBySales(List<Order> orders) {
        String map = orders.stream()
                .filter(order -> {
                    return order.getStatus() != OrderStatus.CANCELLED;
                })
                .flatMap(order -> {
                    return order.getItems().stream();
                })
                .collect(Collectors.groupingBy(
                        OrderItem::getProductName,
                        Collectors.summingInt(OrderItem::getQuantity))
                ).entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No sales");
        return map;
    }

    public static Double averageCheckForDeliveredOrder(List<Order> orders) {
         return orders.stream()
                .filter(order -> order.getStatus() == OrderStatus.DELIVERED)
                .mapToDouble(order->{return
                    order.getItems()
                            .stream()
                            .mapToDouble(OrderItem::getTotalPrice).sum();
                })
                .average()
                .orElse(0.0);
    }

    public static List<Customer> customersWithMoreThanFiveOrders(List<Order> orders) {
        return orders.stream()
                .collect(Collectors
                        .groupingBy(Order::getCustomer,
                                    Collectors.counting()))
                .entrySet()
                .stream()
                .filter(customerLongEntry -> customerLongEntry.getValue()>5)
                .map(Map.Entry::getKey)
                .toList();
    }


    }


