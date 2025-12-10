 public class CreditCardPayment extends Payment implements SecureTransaction {
    private String cardNumber;
    private String cvv;
    
    public CreditCardPayment(double amount, String cardNumber, String cvv) {
        super(amount);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }
    
    // پیاده‌سازی متد اینترفیس
    @Override
    public boolean authenticate() {
        // شبیه‌سازی احراز هویت کارت
        System.out.println("Authenticating credit card: " + maskCardNumber(cardNumber));
        
        // در حالت واقعی، اینجا به بانک متصل می‌شود
        if (cardNumber.length() == 16 && cvv.length() == 3) {
            System.out.println("✓ Authentication successful!");
            return true;
        } else {
            System.out.println("✗ Authentication failed!");
            return false;
        }
    }
    
    // پیاده‌سازی متد انتزاعی
    @Override
    public void process() {
        logTransaction();
        System.out.println("Processing credit card payment...");
        
        if (authenticate()) {
            System.out.println("✓ Payment of " + amount + " Toman processed successfully via Credit Card");
            System.out.println("Sending receipt to email...");
        } else {
            System.out.println("✗ Payment failed due to authentication error");
        }
        System.out.println("===================================");
    }
    
    // متد کمکی برای مخفی کردن شماره کارت
    private String maskCardNumber(String cardNumber) {
        return "**--**-" + cardNumber.substring(12);
    }
}