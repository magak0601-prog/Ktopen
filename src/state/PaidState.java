package state;

public class PaidState implements OrderState {
    @Override
    public void next(Order order) {
        order.setState(new DeliveredState());
    }

    @Override
    public void printStatus() {
        System.out.println("Статус заказа: Оплачен (готовится к отправке)");
    }
}
