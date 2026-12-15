package templateMethod;

public class Coffee extends HotDrink {
    @Override
    protected void brew() {
        System.out.println("Завариваем молотый кофе");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Добавляем сахар и молоко");
    }
}
