import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

interface SecureTransaction {
    boolean authenticate();
}

abstract class Payment {
    protected double amount;
    
    public Payment(double amount) {
        this.amount = amount;
    }
    
    public void logTransaction() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String timestamp = now.format(formatter);
        System.out.println("Transaction logged at " + timestamp + " | Amount: $" + amount);
    }
    
    public abstract void process();
}

class CreditCardPayment extends Payment implements SecureTransaction {
    private String cardNumber;
    private String cvv;
    
    public CreditCardPayment(double amount, String cardNumber, String cvv) {
        super(amount);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }
    
    @Override
    public boolean authenticate() {
        System.out.println("Authenticating credit card " + maskCardNumber(cardNumber) + "...");
        
        if (cardNumber != null && cardNumber.length() == 16 && cvv != null && cvv.length() == 3) {
            System.out.println("Authentication successful!");
            return true;
        } else {
            System.out.println("Authentication failed!");
            return false;
        }
    }
    
    @Override
    public void process() {
        System.out.println("\nProcessing credit card payment...");
        logTransaction();
        
        if (authenticate()) {
            System.out.println("Credit card payment of $" + amount + " processed successfully.");
        } else {
            System.out.println("Payment failed due to authentication error.");
        }
    }
    
    private String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return "****";
        }
        return "****-****-****-" + cardNumber.substring(cardNumber.length() - 4);
    }
}

class CashOnDelivery extends Payment {
    private String deliveryAddress;
    
    public CashOnDelivery(double amount, String deliveryAddress) {
        super(amount);
        this.deliveryAddress = deliveryAddress;
    }
    
    @Override
    public void process() {
        System.out.println("\nProcessing Cash on Delivery...");
        logTransaction();
        System.out.println("Order will be delivered to: " + deliveryAddress);
        System.out.println("Please pay $" + amount + " to the delivery person upon receipt.");
    }
}

public class OnlineStorePaymentSystem {
    public static void main(String[] args) {
        System.out.println("=== Online Store Payment System ===\n");
        
        Payment[] payments = new Payment[3];
        
        payments[0] = new CreditCardPayment(49.99, "1234567812345678", "123");
        
        payments[1] = new CreditCardPayment(29.99, "1234", "12"); // اطلاعات نامعتبر
        
        payments[2] = new CashOnDelivery(15.50, "123 Main St, Tehran");
        
        for (Payment payment : payments) {
            payment.process();
            System.out.println("-----------------------------------");
        }
        
        System.out.println("\n=== Demonstrating SecureTransaction Interface ===");
        SecureTransaction securePayment = (SecureTransaction) payments[0];
        System.out.println("Testing authentication independently: " + securePayment.authenticate());
    }
}