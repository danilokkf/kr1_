package com.chat;

public abstract class MessageDecorator implements Message {
    protected final Message message;

    protected MessageDecorator(Message message) {
        this.message = message;
    }

    @Override
    public String getText() {
        return message.getText();
    }
}
