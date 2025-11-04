package src.infraestructure.repository;

import src.domain.model.Product;
import src.domain.repository.ProductRepository;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryProductRepository implements ProductRepository {
    private final Map<String, Product> products = new ConcurrentHashMap<>();

    @Override
    public void save(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        products.put(product.getId(), product);
    }

    @Override
    public Optional<Product> findById(String productId) {
        return Optional.ofNullable(products.get(productId));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    @Override
    public void delete(String productId) {
        products.remove(productId);
    }

    @Override
    public boolean exists(String productId) {
        return products.containsKey(productId);
    }

    @Override
    public int getTotalQuantity() {
        return products.values().stream()
                .mapToInt(Product::getQuantity)
                .sum();
    }
}

