package src.domain.repository;

import src.domain.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    void save(Product product);
    Optional<Product> findById(String productId);
    List<Product> findAll();
    void delete(String productId);
    boolean exists(String productId);
    int getTotalQuantity();
}
