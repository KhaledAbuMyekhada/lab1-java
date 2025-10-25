package org.example.users;

/**
 * PATTERN: Factory Method (спрощена форма через статичний метод).
 * Інкапсулює логіку вибору конкретного класу.
 */
public class UserFactory {
    public static User createUser(String type, String name) {
        if (type == null) throw new IllegalArgumentException("type is null");
        if (type.equalsIgnoreCase("admin")) {
            return new AdminUser(name);
        } else {
            return new RegularUser(name);
        }
    }
}
