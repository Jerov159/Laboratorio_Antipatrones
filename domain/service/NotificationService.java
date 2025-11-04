
package src.domain.service;

public interface NotificationService {
    void sendOrderConfirmation(String recipient, String orderDetails);
    void sendLowStockAlert(String recipient, String productDetails);
    void sendSaleNotification(String recipient, String saleDetails);
}
