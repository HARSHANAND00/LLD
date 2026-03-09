package StrategyDesignPattern;

public class ShopingCart {
    PayStrategy paymentStrategy;
    int amount;

    public void setPaymentStrategy(PayStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout(int amount) {
        this.amount = amount;
    }

    void pay(){
        this.paymentStrategy.Pay(this.amount);
    }
}
