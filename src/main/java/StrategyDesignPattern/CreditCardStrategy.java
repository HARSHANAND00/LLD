package StrategyDesignPattern;

public class CreditCardStrategy implements PayStrategy{
    String creditCardNumber;
    CreditCardStrategy(String creditCardNumber){
        this.creditCardNumber=creditCardNumber;
    }
     public void Pay(double amount){
        System.out.println("processing the credit card payment of amount "+ amount+" "+this.creditCardNumber);
    }
}
