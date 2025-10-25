package org.example;

import org.example.db.DatabaseConnection;
import org.example.notify.NotificationCenter;
import org.example.notify.UserObserver;
import org.example.users.User;
import org.example.users.UserFactory;

/**
 * Демонстраційна точка входу.
 * Показує роботу патернів: Singleton, Factory Method, Observer.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрація патернів Singleton, Factory Method та Observer ===\n");

        // Singleton — єдине підключення до БД
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        System.out.println("Чи це один і той самий об'єкт? " + (db1 == db2));
        db1.query("SELECT * FROM users");

        // Factory Method — створення різних користувачів
        User admin = UserFactory.createUser("admin", "Олександр");
        User user = UserFactory.createUser("user", "Ірина");
        admin.showRole();
        user.showRole();

        // Observer — шина сповіщень + підписники
        NotificationCenter center = new NotificationCenter();
        UserObserver obs1 = new UserObserver("Олександр");
        UserObserver obs2 = new UserObserver("Ірина");

        center.addObserver(obs1);
        center.addObserver(obs2);

        center.notifyObservers("Нова система оновлень доступна!");
    }
}
