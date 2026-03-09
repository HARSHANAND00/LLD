package StrategyDesignPattern;

public class PayPalStrategy implements PayStrategy{
    String email;
    PayPalStrategy(String email){
        this.email=email;
    }
    public void Pay(double amount){
        System.out.println("processing paypal of amount"+" "+amount+" "+this.email);
    }
}
