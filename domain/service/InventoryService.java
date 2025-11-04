package src.domain.service;

import src.domain.model.Product;
import src.domain.repository.ProductRepository;
import java.util.List;

public class InventoryService {
    private final ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product addProduct(String productName, int quantity) {
        Product product = new Product(productName, quantity);
        productRepository.save(product);
        return product;
    }

    public void addStockToExistingProduct(String productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));
        
        product.addQuantity(quantity);
        productRepository.save(product);
    }

    public void removeProduct(String productId) {
        if (!productRepository.exists(productId)) {
            throw new IllegalArgumentException("Product not found: " + productId);
        }
        productRepository.delete(productId);
    }

    public void processSale(String productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));
        
        product.reduceQuantity(quantity);
        productRepository.save(product);
    }

    public Product getProduct(String productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public int getTotalInventoryQuantity() {
        return productRepository.getTotalQuantity();
    }

    public boolean hasEnoughStock(String productId, int requestedQuantity) {
        return productRepository.findById(productId)
                .map(product -> product.hasEnoughStock(requestedQuantity))
                .orElse(false);
    }
}