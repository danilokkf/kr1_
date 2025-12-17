package com.chat;

public class EncryptedMessage extends MessageDecorator {

    private final int shift;

    public EncryptedMessage(Message message, int shift) {
        super(message);
        this.shift = shift;
    }

    @Override
    public String getText() {
        String base = super.getText();
        StringBuilder sb = new StringBuilder();

        for (char c : base.toCharArray()) {
            sb.append((char) (c + shift));
        }

        return sb.toString();
    }
}
