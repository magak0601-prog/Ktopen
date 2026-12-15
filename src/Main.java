import command.*;
import observer.*;
import state.*;
import strategy.*;
import templateMethod.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("1. STRATEGY");
        ShoppingCart cart = new ShoppingCart();
        cart.setPaymentStrategy(new CardPayment("4276 1111 2222 3333"));
        cart.checkout(1500);
        cart.setPaymentStrategy(new CashPayment());
        cart.checkout(500);

        System.out.println("\n2. OBSERVER");
        YoutubeChannel channel = new YoutubeChannel();
        Subscriber sub1 = new Subscriber("Иван");
        Subscriber sub2 = new Subscriber("Анна");
        channel.subscribe(sub1);
        channel.subscribe(sub2);
        channel.uploadVideo("Урок по Java за 10 минут");

        System.out.println("\n3. COMMAND");
        Light light = new Light();
        RemoteControl remote = new RemoteControl();
        remote.setCommand(new TurnOnCommand(light));
        remote.pressButton();
        remote.setCommand(new TurnOffCommand(light));
        remote.pressButton();

        System.out.println("\n4. STATE");
        Order order = new Order();
        order.printStatus();
        order.nextState();
        order.printStatus();
        order.nextState();
        order.printStatus();
        order.nextState();
        order.printStatus();

        System.out.println("\n5. TEMPLATE METHOD");
        HotDrink tea = new Tea();
        tea.prepareRecipe();
        System.out.println("---");
        HotDrink coffee = new Coffee();
        coffee.prepareRecipe();
    }
}
