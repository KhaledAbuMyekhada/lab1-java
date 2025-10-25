package org.example.notify;

/**
 * Інтерфейс спостерігача (названо AppObserver, щоб не плутатись з java.util.Observer).
 * PATTERN: Observer — підписники реагують на сповіщення.
 */
public interface AppObserver {
    void update(String message);
}
