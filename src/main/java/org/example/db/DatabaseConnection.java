package org.example.db;

/**
 * PATTERN: Singleton
 * Гарантує єдиний екземпляр підключення до БД в межах застосунку.
 */
public final class DatabaseConnection {
    private static DatabaseConnection instance;

    private DatabaseConnection() {
        System.out.println("Підключення до бази даних створено.");
    }

    /** Потокобезпечна (проста) версія — синхронізований доступ. */
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public void query(String sql) {
        System.out.println("Виконується запит: " + sql);
    }
}
