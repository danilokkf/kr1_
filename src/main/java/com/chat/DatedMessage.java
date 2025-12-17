package com.chat;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DatedMessage extends MessageDecorator {

    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public DatedMessage(Message message) {
        super(message);
    }

    @Override
    public String getText() {
        String base = super.getText();
        String now = LocalDateTime.now().format(formatter);
        return "[" + now + "] " + base;
    }
}
