package src.domain.service;

import src.domain.model.Order;
import src.domain.model.Product;
import src.domain.repository.OrderRepository;
import src.domain.repository.ProductRepository;
import java.util.List;

public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public Order createOrder(String productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));
        
        if (!product.hasEnoughStock(quantity)) {
            throw new IllegalStateException("Insufficient stock for product: " + product.getName());
        }

        Order order = new Order(productId, product.getName(), quantity);
        orderRepository.save(order);
        return order;
    }

    public void completeOrder(String orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
        
        order.complete();
        orderRepository.save(order);
    }

    public void cancelOrder(String orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
        
        order.cancel();
        orderRepository.save(order);
    }

    public Order getOrder(String orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByProduct(String productId) {
        return orderRepository.findByProductId(productId);
    }
}
