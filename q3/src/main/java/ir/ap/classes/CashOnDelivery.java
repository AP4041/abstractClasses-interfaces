 public class CashOnDelivery extends Payment {
    private String address;
    
    public CashOnDelivery(double amount, String address) {
        super(amount);
        this.address = address;
    }
    
    // پیاده‌سازی متد انتزاعی
    @Override
    public void process() {
        logTransaction();
        System.out.println("Processing Cash on Delivery...");
        System.out.println("Delivery Address: " + address);
        System.out.println("✓ Order confirmed. Pay " + amount + " Toman upon delivery");
        System.out.println("Estimated delivery: 2-3 business days");
        System.out.println("===================================");
    }
}