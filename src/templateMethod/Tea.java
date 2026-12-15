package templateMethod;

public class Tea extends HotDrink {
    @Override
    protected void brew() {
        System.out.println("Завариваем пакетик чая");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Добавляем лимон");
    }
}
