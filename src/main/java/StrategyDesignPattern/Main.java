package StrategyDesignPattern;

public class Main {
    public static void main(String[] args) {
        ShopingCart sp= new ShopingCart();
        sp.checkout(100);
        sp.setPaymentStrategy(new CreditCardStrategy("1234"));
        sp.pay();
        sp.checkout(200);
        sp.setPaymentStrategy(new PayPalStrategy("harshanandsv@gmail.com"));
        sp.pay();
    }
}
