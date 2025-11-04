package src.notification;

import src.domain.service.NotificationService;

public class EmailNotificationService implements NotificationService {
    
    @Override
    public void sendOrderConfirmation(String recipient, String orderDetails) {
        sendEmail(recipient, "Order Confirmation", orderDetails);
    }

    @Override
    public void sendLowStockAlert(String recipient, String productDetails) {
        sendEmail(recipient, "Low Stock Alert", productDetails);
    }

    @Override
    public void sendSaleNotification(String recipient, String saleDetails) {
        sendEmail(recipient, "Sale Processed", saleDetails);
    }

    private void sendEmail(String to, String subject, String body) {
        // Aquí iría la integración real con JavaMail, SendGrid, AWS SES, etc.
        System.out.println("=== EMAIL SENT ===");
        System.out.println("To: " + to);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);
        System.out.println("==================\n");
    }
}
