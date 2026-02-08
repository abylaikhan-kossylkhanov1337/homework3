public class OrderApp {
    //задание номер 1
    public static void main(String[] args) {

        Order order = new Order("Laptop", 2, 1000);

        OrderPriceCalculator calculator = new OrderPriceCalculator();
        double totalPrice = calculator.calculateTotalPrice(order);
        System.out.println("Total price: " + totalPrice);

        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.processPayment("VISA");

        NotificationService notificationService = new NotificationService();
        notificationService.sendConfirmationEmail("user@mail.com");
    }
}


class Order {
    private String productName;
    private int quantity;
    private double price;

    public Order(String productName, int quantity, double price) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }
}


class OrderPriceCalculator {
    public double calculateTotalPrice(Order order) {
        return order.getQuantity() * order.getPrice() * 0.9;
    }
}


class PaymentProcessor {
    public void processPayment(String paymentDetails) {
        System.out.println("Payment processed using: " + paymentDetails);
    }
}


class NotificationService {
    public void sendConfirmationEmail(String email) {
        System.out.println("Confirmation email sent to: " + email);
    }
}
