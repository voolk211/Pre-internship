package org.example.test.SalesAndCustomerAnalysisTest;

import org.example.SalesAndCustomerAnalysis.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

public class OrderMetricsTest {

    private static List<Order> ORDERS;
    private static List<Customer> CUSTOMERS;
    private static final List<Order> ZERO_ORDERS = new ArrayList<>();

    @BeforeAll
    static void setup(){
        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer(25, "New York", "C001", "alice@example.com", "Alice", LocalDateTime.of(2020, 5, 1, 10, 30, 0, 0)));
        customers.add(new Customer(30, "Los Angeles", "C002", "bob@example.com", "Bob", LocalDateTime.of(2019, 8, 15, 14, 45, 0, 0)));
        customers.add(new Customer(28, "Chicago", "C003", "carol@example.com", "Carol", LocalDateTime.of(2021, 3, 20, 16, 0, 0, 0)));
        customers.add(new Customer(35, "San Francisco", "C004", "david@example.com", "David", LocalDateTime.of(2018, 6, 25, 12, 0, 0, 0)));
        customers.add(new Customer(40, "Miami", "C005", "eve@example.com", "Eve", LocalDateTime.of(2015, 1, 10, 9, 0, 0, 0)));
        customers.add(new Customer(22, "Seattle", "C006", "frank@example.com", "Frank", LocalDateTime.of(2022, 1, 5, 11, 20, 0, 0)));
        customers.add(new Customer(33, "Boston", "C007", "grace@example.com", "Grace", LocalDateTime.of(2021, 11, 12, 15, 10, 0, 0)));

        List<Order> orders = new ArrayList<>();

        List<OrderItem> items1 = new ArrayList<>();
        items1.add(new OrderItem(Category.ELECTRONICS, 999.99, "Laptop", 1));
        items1.add(new OrderItem(Category.BOOKS, 19.99, "Java Programming", 2));
        orders.add(new Order(customers.get(0), items1, LocalDateTime.of(2023, 12, 15, 8, 0, 0, 0), "O001", OrderStatus.NEW));

        List<OrderItem> items2 = new ArrayList<>();
        items2.add(new OrderItem(Category.CLOTHING, 49.99, "T-shirt", 4));
        orders.add(new Order(customers.get(0), items2, LocalDateTime.of(2023, 12, 20, 9, 15, 0, 0), "O006", OrderStatus.PROCESSING));

        List<OrderItem> items3 = new ArrayList<>();
        items3.add(new OrderItem(Category.BOOKS, 25.99, "Design Patterns", 1));
        items3.add(new OrderItem(Category.HOME, 29.99, "Candle Set", 2));
        orders.add(new Order(customers.get(1), items3, LocalDateTime.of(2023, 12, 16, 11, 30, 0, 0), "O002", OrderStatus.SHIPPED));

        List<OrderItem> items4 = new ArrayList<>();
        items4.add(new OrderItem(Category.ELECTRONICS, 150.00, "Bluetooth Speaker", 1));
        orders.add(new Order(customers.get(1), items4, LocalDateTime.of(2023, 12, 22, 14, 45, 0, 0), "O007", OrderStatus.NEW));

        List<OrderItem> items5 = new ArrayList<>();
        items5.add(new OrderItem(Category.TOYS, 19.99, "Doll Set", 1));
        items5.add(new OrderItem(Category.CLOTHING, 9.99, "Socks", 3));
        orders.add(new Order(customers.get(2), items5, LocalDateTime.of(2023, 12, 18, 10, 0, 0, 0), "O003", OrderStatus.DELIVERED));

        List<OrderItem> items6 = new ArrayList<>();
        items6.add(new OrderItem(Category.HOME, 50.00, "Decorative Vase", 1));
        orders.add(new Order(customers.get(3), items6, LocalDateTime.of(2023, 12, 19, 12, 30, 0, 0), "O004", OrderStatus.CANCELLED));

        List<OrderItem> items7 = new ArrayList<>();
        items7.add(new OrderItem(Category.BOOKS, 20.00, "Cooking 101", 1));
        orders.add(new Order(customers.get(4), items7, LocalDateTime.of(2023, 12, 14, 16, 0, 0, 0), "O005", OrderStatus.SHIPPED));

        List<OrderItem> items8 = new ArrayList<>();
        items8.add(new OrderItem(Category.ELECTRONICS, 99.99, "Smart Watch", 1));
        items8.add(new OrderItem(Category.BOOKS, 15.99, "Python for Beginners", 1));
        orders.add(new Order(customers.get(4), items8, LocalDateTime.of(2023, 12, 23, 13, 0, 0, 0), "O008", OrderStatus.PROCESSING));

        List<OrderItem> items9 = new ArrayList<>();
        items9.add(new OrderItem(Category.BEAUTY, 25.99, "Face Cream", 1));
        orders.add(new Order(customers.get(0), items9, LocalDateTime.of(2023, 12, 24, 17, 0, 0, 0), "O009", OrderStatus.SHIPPED));

        List<OrderItem> items10 = new ArrayList<>();
        items10.add(new OrderItem(Category.CLOTHING, 29.99, "Sweater", 2));
        items10.add(new OrderItem(Category.BOOKS, 35.99, "The Great Gatsby", 1));
        orders.add(new Order(customers.get(1), items10, LocalDateTime.of(2023, 12, 26, 18, 0, 0, 0), "O010", OrderStatus.DELIVERED));

        List<OrderItem> items11 = new ArrayList<>();
        items11.add(new OrderItem(Category.CLOTHING, 49.99, "T-shirt", 2)); // +2 T-shirts
        orders.add(new Order(customers.get(5), items11, LocalDateTime.of(2023, 12, 27, 10, 0, 0, 0), "O011", OrderStatus.DELIVERED));

        List<OrderItem> items12 = new ArrayList<>();
        items12.add(new OrderItem(Category.CLOTHING, 49.99, "T-shirt", 2)); // +2 T-shirts
        items12.add(new OrderItem(Category.CLOTHING, 9.99, "Socks", 4));     // +4 Socks
        orders.add(new Order(customers.get(6), items12, LocalDateTime.of(2023, 12, 28, 14, 30, 0, 0), "O012", OrderStatus.SHIPPED));

        List<OrderItem> items13 = new ArrayList<>();
        items13.add(new OrderItem(Category.BOOKS, 19.99, "Java Programming", 3)); // +3 books
        orders.add(new Order(customers.get(0), items13, LocalDateTime.of(2023, 12, 29, 9, 45, 0, 0), "O013", OrderStatus.PROCESSING));
        CUSTOMERS = customers;
        ORDERS = orders;
    }

    @Test
    void shouldCalculateListOfUniqueCities(){
        List<String> cities = OrderMetrics.listOfUniqueCities(ORDERS);
        List<String> cities0 = OrderMetrics.listOfUniqueCities(ZERO_ORDERS);
        assertAll(
                () -> assertEquals(7, cities.size()),
                () -> assertEquals(0, cities0.size()),
                () -> assertTrue(cities.contains("New York")),
                () -> assertTrue(cities.contains("Los Angeles"))
        );
    }

    @Test
    void shouldCalculateTotalIncome(){
        Double income = OrderMetrics.totalIncome(ORDERS);
        Double income0 = OrderMetrics.totalIncome(ZERO_ORDERS);
        assertAll(
                () -> assertEquals(245.91, income, 0.01),
                () -> assertEquals(0.0, income0, 0.01)
        );
    }

    @Test
    void shouldCalculateMostPopularProductBySales(){
        String product = OrderMetrics.mostPopularProductBySales(ORDERS);
        String product0 = OrderMetrics.mostPopularProductBySales(ZERO_ORDERS);
        assertAll(
                () -> assertEquals("T-shirt", product),
                () -> assertEquals("No sales", product0)
        );
    }

    @Test
    void shouldCalculateAverageCheckForDeliveredOrder(){
        Double check = OrderMetrics.averageCheckForDeliveredOrder(ORDERS);
        Double check0 = OrderMetrics.averageCheckForDeliveredOrder(ZERO_ORDERS);
        assertAll(
                () -> assertEquals(81.97, check, 0.01),
                () ->  assertEquals(0.0, check0, 0.01)
        );
    }

    @Test
    void shouldCalculateCustomersWithMoreThanFiveOrders(){
        ArrayList<Order> newOrders = new ArrayList<>(ORDERS);
        List<OrderItem> newItems1 = new ArrayList<>();
        List<OrderItem> newItems2 = new ArrayList<>();

        newItems1.add(new OrderItem(Category.BOOKS, 19.99, "Java Programming", 3));
        newItems1.add(new OrderItem(Category.BOOKS, 29.99, "Keyboard", 1));

        newOrders.add(new Order(CUSTOMERS.get(0), newItems1, LocalDateTime.of(2026, 12, 15, 8, 0, 0, 0), "O014", OrderStatus.DELIVERED));
        newOrders.add(new Order(CUSTOMERS.get(0), newItems2, LocalDateTime.of(2027, 12, 15, 8, 0, 0, 0), "O015", OrderStatus.SHIPPED));


        List<Customer> customers = OrderMetrics.customersWithMoreThanFiveOrders(ORDERS);
        List<Customer> customers0 = OrderMetrics.customersWithMoreThanFiveOrders(ZERO_ORDERS);
        List<Customer> customers1 = OrderMetrics.customersWithMoreThanFiveOrders(newOrders);
        assertAll(
                () -> assertEquals(0, customers.size()),
                () -> assertEquals(0, customers0.size()),
                () -> assertEquals(1, customers1.size())
        );
    }

}
