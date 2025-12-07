package main.java.com.example;

public class CashOnDelivery extends Payment{
    private String address;

    public CashOnDelivery(double amount , String adress){
        super(amount);
        this.address = address;

    }

    @Override
    public void process(){
        System.out.println("The Adress Is " + address);
        logTransaction();
    }
    
}
