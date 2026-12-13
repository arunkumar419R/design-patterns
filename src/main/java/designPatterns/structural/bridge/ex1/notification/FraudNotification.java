package designPatterns.structural.bridge.ex1.notification;

import designPatterns.structural.bridge.ex1.message.MessageSender;

public class FraudNotification extends Notification {
    public FraudNotification(MessageSender messageSender) {
        super(messageSender);
    }

    @Override
    public void send() {
        messageProvider.send("Fraud message");
    }
}
