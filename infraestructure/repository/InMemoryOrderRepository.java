package src.infraestructure.repository;

import src.domain.model.Order;
import src.domain.repository.OrderRepository;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InMemoryOrderRepository implements OrderRepository {
    private final Map<String, Order> orders = new ConcurrentHashMap<>();

    @Override
    public void save(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        orders.put(order.getOrderId(), order);
    }

    @Override
    public Optional<Order> findById(String orderId) {
        return Optional.ofNullable(orders.get(orderId));
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }

    @Override
    public List<Order> findByProductId(String productId) {
        return orders.values().stream()
                .filter(order -> order.getProductId().equals(productId))
                .collect(Collectors.toList());
    }

    @Override
    public void delete(String orderId) {
        orders.remove(orderId);
    }
}