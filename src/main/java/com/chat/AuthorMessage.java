package com.chat;

public class AuthorMessage extends MessageDecorator {

    private static final String AUTHOR =
            "Музиченко Данило (muzychenkodanylo)";

    public AuthorMessage(Message message) {
        super(message);
    }

    @Override
    public String getText() {
        return super.getText() + " [Автор: " + AUTHOR + "]";
    }
}
