 import java.util.Date;

public abstract class Payment {
    protected double amount;
    
    public Payment(double amount) {
        this.amount = amount;
    }
    
    // متد پیاده‌شده
    public void logTransaction() {
        Date now = new Date();
        System.out.println("Transaction Log:");
        System.out.println("Date: " + now);
        System.out.println("Amount: " + amount + " Toman");
        System.out.println("-------------------");
    }
    
    // متد انتزاعی برای اجرای پرداخت
    public abstract void process();
}