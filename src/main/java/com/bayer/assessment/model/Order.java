package com.bayer.assessment.model;

/**
 * Order represents a customer's order in the system.
 * <p>
 * Responsibilities:
 * - Store order information including user, product, quantity, and price.
 * - Provide standard getters and setters for accessing and modifying order data.
 * - Provide a readable string representation for logging and debugging purposes.
 * <p>
 * Example usage in logging:
 * LOGGER.info("Processing order: {}", order);
 */
public class Order {
    private String userId;
    private String orderId;
    private String product;
    private int quantity;
    private double price;

    /**
     * Default constructor required for deserialization (e.g., JSON -> Order)
     */
    public Order() {
    }

    /**
     * Parameterized constructor for creating an Order object
     *
     * @param userId   ID of the user placing the order
     * @param orderId  Unique ID for the order
     * @param product  Product name
     * @param quantity Quantity ordered
     * @param price    Price of the order
     */
    public Order(String userId, String orderId, String product, int quantity, double price) {
        this.userId = userId;
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
    }

    // Getters and Setters
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Provides a string representation of the Order object for logging.
     * <p>
     * Example log:
     * "Order{userId='u123', orderId='o456', product='Laptop', quantity=2, price=1500.0}"
     */
    @Override
    public String toString() {
        return "Order{" +
                "userId='" + userId + '\'' +
                "orderId='" + orderId + '\'' +
                ", product='" + product + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                '}';
    }
}
