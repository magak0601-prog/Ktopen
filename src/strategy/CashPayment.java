package strategy;

public class CashPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Оплата наличными на сумму " + amount + " руб.");
    }
}
