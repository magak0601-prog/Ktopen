package templateMethod;

public abstract class HotDrink {
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        addCondiments();
    }

    private void boilWater() {
        System.out.println("Кипятим воду");
    }

    private void pourInCup() {
        System.out.println("Наливаем в кружку");
    }

    protected abstract void brew();
    protected abstract void addCondiments();
}
