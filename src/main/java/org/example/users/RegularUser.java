package org.example.users;

/** Конкретний продукт фабрики: Звичайний користувач. */
public class RegularUser extends User {
    public RegularUser(String name) { this.name = name; }

    @Override
    public void showRole() {
        System.out.println(name + " — Звичайний користувач.");
    }
}
