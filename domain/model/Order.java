package src.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Order {
    private final String orderId;
    private final String productId;
    private final String productName;
    private final int quantity;
    private final LocalDateTime createdAt;
    private OrderStatus status;

    public Order(String productId, String productName, int quantity) {
        this.orderId = UUID.randomUUID().toString();
        this.productId = validateProductId(productId);
        this.productName = validateProductName(productName);
        this.quantity = validateQuantity(quantity);
        this.createdAt = LocalDateTime.now();
        this.status = OrderStatus.PENDING;
    }

    private String validateProductId(String productId) {
        if (productId == null || productId.trim().isEmpty()) {
            throw new IllegalArgumentException("Product ID cannot be null or empty");
        }
        return productId;
    }

    private String validateProductName(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        return productName;
    }

    private int validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        return quantity;
    }

    public void complete() {
        if (status == OrderStatus.COMPLETED) {
            throw new IllegalStateException("Order is already completed");
        }
        if (status == OrderStatus.CANCELLED) {
            throw new IllegalStateException("Cannot complete a cancelled order");
        }
        this.status = OrderStatus.COMPLETED;
    }

    public void cancel() {
        if (status == OrderStatus.COMPLETED) {
            throw new IllegalStateException("Cannot cancel a completed order");
        }
        this.status = OrderStatus.CANCELLED;
    }

    public String getOrderId() { return orderId; }
    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public OrderStatus getStatus() { return status; }

    @Override
    public String toString() {
        return "Order{orderId='" + orderId + "', productId='" + productId + 
               "', productName='" + productName + "', quantity=" + quantity + 
               ", status=" + status + ", createdAt=" + createdAt + "}";
    }

    public enum OrderStatus {
        PENDING, COMPLETED, CANCELLED
    }
}
