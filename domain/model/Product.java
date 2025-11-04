package src.domain.model;

import java.util.Objects;
import java.util.UUID;

public class Product {
    private final String id;
    private final String name;
    private int quantity;

    public Product(String name, int quantity) {
        this.id = UUID.randomUUID().toString();
        this.name = validateName(name);
        this.quantity = validateQuantity(quantity);
    }

    public Product(String id, String name, int quantity) {
        this.id = validateId(id);
        this.name = validateName(name);
        this.quantity = validateQuantity(quantity);
    }

    private String validateId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Product ID cannot be null or empty");
        }
        return id;
    }

    private String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        return name;
    }

    private int validateQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        return quantity;
    }

    public void addQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount to add must be positive");
        }
        this.quantity += amount;
    }

    public void reduceQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount to reduce must be positive");
        }
        if (this.quantity < amount) {
            throw new IllegalStateException(
                "Insufficient stock. Available: " + this.quantity + ", Requested: " + amount
            );
        }
        this.quantity -= amount;
    }

    public boolean hasEnoughStock(int requestedAmount) {
        return this.quantity >= requestedAmount;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Product{id='" + id + "', name='" + name + "', quantity=" + quantity + "}";
    }
}