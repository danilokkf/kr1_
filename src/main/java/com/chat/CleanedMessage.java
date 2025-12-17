package com.chat;

public class CleanedMessage extends MessageDecorator {

    public CleanedMessage(Message message) {
        super(message);
    }

    @Override
    public String getText() {
        String original = super.getText();
        // 1) обрізаємо пробіли з країв
        String trimmed = original.trim();
        // 2) кілька пробілів підряд замінюємо на один
        return trimmed.replaceAll("\\s+", " ");
    }
}
