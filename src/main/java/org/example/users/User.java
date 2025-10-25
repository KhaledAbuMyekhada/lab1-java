package org.example.users;

/**
 * Абстракція користувача системи.
 * Використовується у Factory Method для створення конкретних типів.
 */
public abstract class User {
    protected String name;
    public abstract void showRole();
}
