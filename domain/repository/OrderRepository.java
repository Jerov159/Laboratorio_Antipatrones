package src.domain.repository;

import src.domain.model.Order;
import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    void save(Order order);
    Optional<Order> findById(String orderId);
    List<Order> findAll();
    List<Order> findByProductId(String productId);
    void delete(String orderId);
}
