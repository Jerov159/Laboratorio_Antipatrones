package src.application.view;

import src.domain.model.Order;
import src.domain.model.Product;
import java.util.List;

public class ConsoleView {

    public void displayInventory(List<Product> products, int totalQuantity) {
        System.out.println("\n========== INVENTORY ==========");
        System.out.println("Total products: " + totalQuantity);
        System.out.println("-------------------------------");
        
        if (products.isEmpty()) {
            System.out.println("No products in inventory");
        } else {
            products.forEach(product -> 
                System.out.printf("ID: %s | Name: %s | Quantity: %d%n",
                    product.getId(), product.getName(), product.getQuantity())
            );
        }
        System.out.println("===============================\n");
    }

    public void displayOrders(List<Order> orders) {
        System.out.println("\n========== ORDERS ==========");
        
        if (orders.isEmpty()) {
            System.out.println("No orders found");
        } else {
            orders.forEach(order ->
                System.out.printf("Order ID: %s | Product: %s | Quantity: %d | Status: %s%n",
                    order.getOrderId(), order.getProductName(), 
                    order.getQuantity(), order.getStatus())
            );
        }
        System.out.println("============================\n");
    }

    public void displaySuccess(String message) {
        System.out.println("✓ SUCCESS: " + message + "\n");
    }

    public void displayError(String message) {
        System.out.println("✗ ERROR: " + message + "\n");
    }

    public void displayProductAdded(Product product) {
        System.out.printf("✓ Product added: %s (ID: %s, Quantity: %d)%n%n",
            product.getName(), product.getId(), product.getQuantity());
    }

    public void displaySaleProcessed(String productId, int quantity) {
        System.out.printf("✓ Sale processed: Product %s, Quantity: %d%n%n",
            productId, quantity);
    }

    public void displayOrderCreated(Order order) {
        System.out.printf("✓ Order created: %s (Product: %s, Quantity: %d)%n%n",
            order.getOrderId(), order.getProductName(), order.getQuantity());
    }
}
