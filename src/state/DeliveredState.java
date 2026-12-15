package state;

public class DeliveredState implements OrderState {
    @Override
    public void next(Order order) {
        System.out.println("Заказ уже доставлен, дальше менять статус нельзя.");
    }

    @Override
    public void printStatus() {
        System.out.println("Статус заказа: Доставлен");
    }
}
