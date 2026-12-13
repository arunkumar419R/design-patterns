package designPatterns.structural.bridge.ex1.notification;

import designPatterns.structural.bridge.ex1.message.MessageSender;

public class TransactionNotification extends Notification {
    public TransactionNotification(MessageSender messageSender) {
        super(messageSender);
    }

    @Override
    public void send() {
        messageProvider.send("Transaction message");
    }
}
