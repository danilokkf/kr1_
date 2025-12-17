package com.chat;

public class Main {
    public static void main(String[] args) {

        // 0) Базовий текст (спеціально з зайвими пробілами)
        Message msg = new TextMessage("   Привіт     світ!    ");

        System.out.println("Крок 0 (база):");
        System.out.println(msg.getText());
        System.out.println();

        // 1) Очистка
        msg = new CleanedMessage(msg);
        System.out.println("Крок 1 (очищення):");
        System.out.println(msg.getText());
        System.out.println();

        // 2) Дата і час
        msg = new DatedMessage(msg);
        System.out.println("Крок 2 (дата/час):");
        System.out.println(msg.getText());
        System.out.println();

        // 3) Автор (впиши своє ПІБ)
        msg = new AuthorMessage(msg);
        System.out.println("Крок 3 (автор):");
        System.out.println(msg.getText());
        System.out.println();

        // 4) Шифрування (наприклад shift = 2)
        msg = new EncryptedMessage(msg, 2);
        System.out.println("Крок 4 (шифрування):");
        System.out.println(msg.getText());
        System.out.println();
    }
}
