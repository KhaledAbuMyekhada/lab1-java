package org.example.notify;

import java.util.ArrayList;
import java.util.List;

/**
 * Subect/Publisher (шина подій).
 * Дозволяє додавати/видаляти підписників і розсилати повідомлення.
 */
public class NotificationCenter {
    private final List<AppObserver> observers = new ArrayList<>();

    public void addObserver(AppObserver observer) { observers.add(observer); }
    public void removeObserver(AppObserver observer) { observers.remove(observer); }

    public void notifyObservers(String message) {
        for (AppObserver o : observers) {
            o.update(message);
        }
    }
}
