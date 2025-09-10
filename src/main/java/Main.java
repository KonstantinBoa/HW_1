// src/main/java/org/example/Main.java
package org.example;

import java.nio.charset.Charset;

public class Main {
    public static void main(String[] args) {
        // Проверка текущей кодировки JVM
        System.out.println("Default charset: " + Charset.defaultCharset());

        // Сам вывод задачи
        System.out.println("3");
        System.out.println("2");
        System.out.println("1");
        System.out.println("Поехали!!!");
    }
}
