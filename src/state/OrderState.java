package state;

public interface OrderState {
    void next(Order order);
    void printStatus();
}
