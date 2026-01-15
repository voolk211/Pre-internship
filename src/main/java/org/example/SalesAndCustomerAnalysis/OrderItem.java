package org.example.SalesAndCustomerAnalysis;

public class OrderItem {
        private String productName;
        private int quantity;
        private double price;
        private Category category;

        public OrderItem(Category category, double price, String productName, int quantity) {
            this.category = category;
            this.price = price;
            this.productName = productName;
            this.quantity = quantity;
        }

        public Category getCategory() {
            return category;
        }

        public void setCategory(Category category) {
            this.category = category;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public double getTotalPrice() {
            return quantity * price;
        }
    }
