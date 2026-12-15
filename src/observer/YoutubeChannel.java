package observer;

import java.util.ArrayList;
import java.util.List;

public class YoutubeChannel {
    private List<Observer> subscribers = new ArrayList<>();

    public void subscribe(Observer observer) {
        subscribers.add(observer);
    }

    public void unsubscribe(Observer observer) {
        subscribers.remove(observer);
    }

    public void uploadVideo(String title) {
        System.out.println("Канал загрузил видео: " + title);
        for (Observer sub : subscribers) {
            sub.update(title);
        }
    }
}
