package org.example.users;

/** Конкретний продукт фабрики: Адміністратор. */
public class AdminUser extends User {
    public AdminUser(String name) { this.name = name; }

    @Override
    public void showRole() {
        System.out.println(name + " — Адміністратор системи.");
    }
}
