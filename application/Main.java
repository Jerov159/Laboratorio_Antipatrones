package src.application;

import src.application.usecase.CreateOrderUseCase;
import src.application.view.ConsoleView;
import src.domain.model.Order;
import src.domain.model.Product;
import src.domain.repository.OrderRepository;
import src.domain.repository.ProductRepository;
import src.domain.service.InventoryService;
import src.domain.service.NotificationService;
import src.domain.service.OrderService;
import src.infrastructure.notification.EmailNotificationService;
import src.infrastructure.repository.InMemoryOrderRepository;
import src.infrastructure.repository.InMemoryProductRepository;

public class Main {
    public static void main(String[] args) {
        // Configuración de dependencias (Dependency Injection manual)
        ProductRepository productRepo = new InMemoryProductRepository();
        OrderRepository orderRepo = new InMemoryOrderRepository();
        NotificationService notificationService = new EmailNotificationService();

        InventoryService inventoryService = new InventoryService(productRepo);
        OrderService orderService = new OrderService(orderRepo, productRepo);
        CreateOrderUseCase createOrderUseCase = new CreateOrderUseCase(
            orderService, inventoryService, notificationService
        );

        ConsoleView view = new ConsoleView();

        try {
            // 1. Agregar productos al inventario
            System.out.println("=== Adding Products ===");
            Product laptop = inventoryService.addProduct("Laptop Dell XPS 15", 10);
            view.displayProductAdded(laptop);

            Product mouse = inventoryService.addProduct("Logitech MX Master 3", 50);
            view.displayProductAdded(mouse);

            Product keyboard = inventoryService.addProduct("Mechanical Keyboard", 25);
            view.displayProductAdded(keyboard);

            // 2. Mostrar inventario
            view.displayInventory(
                inventoryService.getAllProducts(),
                inventoryService.getTotalInventoryQuantity()
            );

            // 3. Crear orden (valida stock, reduce inventario, envía email)
            System.out.println("=== Creating Order ===");
            Order order1 = createOrderUseCase.execute(
                laptop.getId(), 2, "customer1@example.com"
            );
            view.displayOrderCreated(order1);

            // 4. Mostrar inventario actualizado
            view.displayInventory(
                inventoryService.getAllProducts(),
                inventoryService.getTotalInventoryQuantity()
            );

            // 5. Crear otra orden
            Order order2 = createOrderUseCase.execute(
                mouse.getId(), 5, "customer2@example.com"
            );
            view.displayOrderCreated(order2);

            // 6. Mostrar todas las órdenes
            view.displayOrders(orderService.getAllOrders());

            // 7. Intentar crear orden sin stock suficiente
            System.out.println("=== Attempting Order with Insufficient Stock ===");
            try {
                createOrderUseCase.execute(laptop.getId(), 100, "customer3@example.com");
            } catch (IllegalStateException e) {
                view.displayError(e.getMessage());
            }

            // 8. Agregar stock a producto existente
            System.out.println("=== Adding Stock to Existing Product ===");
            inventoryService.addStockToExistingProduct(laptop.getId(), 20);
            view.displaySuccess("Added 20 units to " + laptop.getName());

            // 9. Mostrar inventario final
            view.displayInventory(
                inventoryService.getAllProducts(),
                inventoryService.getTotalInventoryQuantity()
            );

        } catch (Exception e) {
            view.displayError("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
