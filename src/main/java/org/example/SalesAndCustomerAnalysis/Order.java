package org.example.SalesAndCustomerAnalysis;

import java.time.LocalDateTime;
import java.util.List;

public class Order {
        private String orderId;
        private LocalDateTime orderDate;
        private Customer customer;
        private List<OrderItem> items;
        private OrderStatus status;

        public Order(String orderId, LocalDateTime orderDate, Customer customer) {
            this.orderId = orderId;
            this.orderDate = orderDate;
            this.customer = customer;
        }

        public Order(Customer customer, List<OrderItem> items, String orderId, LocalDateTime orderDate) {
            this.customer = customer;
            this.items = items;
            this.orderId = orderId;
            this.orderDate = orderDate;
        }

        public Order(Customer customer, List<OrderItem> items, LocalDateTime orderDate, String orderId, OrderStatus status) {
            this.customer = customer;
            this.items = items;
            this.orderDate = orderDate;
            this.orderId = orderId;
            this.status = status;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public LocalDateTime getOrderDate() {
            return orderDate;
        }

        public void setOrderDate(LocalDateTime orderDate) {
            this.orderDate = orderDate;
        }

        public Customer getCustomer() {
            return customer;
        }

        public void setCustomer(Customer customer) {
            this.customer = customer;
        }

        public List<OrderItem> getItems() {
            return items;
        }

        public void setItems(List<OrderItem> items) {
            this.items = items;
        }

        public OrderStatus getStatus() {
            return status;
        }

        public void setStatus(OrderStatus status) {
            this.status = status;
        }

        public void displayOrderInfo() {
            System.out.println("Order ID: " + orderId);
            System.out.println("Order Date: " + orderDate);
            System.out.println("Order Status: " + status);

            System.out.println("Customer Information:");
            System.out.println("Name: " + customer.getName());
            System.out.println("Customer ID: " + customer.getCustomerId());
            System.out.println("Email: " + customer.getEmail());
            System.out.println("Age: " + customer.getAge());
            System.out.println("City: " + customer.getCity());
            System.out.println("Registered at: " + customer.getRegisteredAt());

            System.out.println("Order Items:");
            double totalPrice = 0;
            for (OrderItem item : items) {
                System.out.println("Product: " + item.getProductName() + ", Category: " + item.getCategory() + ", Quantity: " + item.getQuantity() + ", Price: $" + item.getPrice());
                totalPrice += item.getTotalPrice();
            }
            System.out.println("Total Order Price: $" + totalPrice);
            System.out.println("------------------------------------");
        }

    }
