package observer;

public class Subscriber implements Observer {
    private String name;

    public Subscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(String videoTitle) {
        System.out.println(name + " получил уведомление: вышло новое видео '" + videoTitle + "'");
    }
}
