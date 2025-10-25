package org.example.notify;

/** Конкретний спостерігач, який виводить повідомлення у консоль. */
public class UserObserver implements AppObserver {
    private final String name;

    public UserObserver(String name) { this.name = name; }

    @Override
    public void update(String message) {
        System.out.println(name + " отримав сповіщення: " + message);
    }
}
