package src.application.usecase;

import src.domain.model.Order;
import src.domain.service.InventoryService;
import src.domain.service.NotificationService;
import src.domain.service.OrderService;

public class CreateOrderUseCase {
    private final OrderService orderService;
    private final InventoryService inventoryService;
    private final NotificationService notificationService;

    public CreateOrderUseCase(OrderService orderService, 
                              InventoryService inventoryService,
                              NotificationService notificationService) {
        this.orderService = orderService;
        this.inventoryService = inventoryService;
        this.notificationService = notificationService;
    }

    public Order execute(String productId, int quantity, String customerEmail) {
        // 1. Validar stock disponible
        if (!inventoryService.hasEnoughStock(productId, quantity)) {
            throw new IllegalStateException("Insufficient stock for the requested quantity");
        }

        // 2. Crear la orden
        Order order = orderService.createOrder(productId, quantity);

        // 3. Reducir inventario
        inventoryService.processSale(productId, quantity);

        // 4. Completar la orden
        orderService.completeOrder(order.getOrderId());

        // 5. Enviar confirmación
        String orderDetails = String.format(
            "Order ID: %s\nProduct: %s\nQuantity: %d\nStatus: %s",
            order.getOrderId(),
            order.getProductName(),
            order.getQuantity(),
            order.getStatus()
        );
        notificationService.sendOrderConfirmation(customerEmail, orderDetails);

        return order;
    }
}
