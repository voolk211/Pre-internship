package org.example.SalesAndCustomerAnalysis;

import java.time.LocalDateTime;

public class Customer {
        private String customerId;
        private String name;
        private String email;
        private LocalDateTime registeredAt;
        private int age;
        private String city;

        public Customer(int age, String city, String customerId, String email, String name, LocalDateTime registeredAt) {
            this.age = age;
            this.city = city;
            this.customerId = customerId;
            this.email = email;
            this.name = name;
            this.registeredAt = registeredAt;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getCustomerId() {
            return customerId;
        }

        public void setCustomerId(String customerId) {
            this.customerId = customerId;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public LocalDateTime getRegisteredAt() {
            return registeredAt;
        }

        public void setRegisteredAt(LocalDateTime registeredAt) {
            this.registeredAt = registeredAt;
        }
    }
