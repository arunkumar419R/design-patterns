package designPatterns.structural.bridge.ex1.notification;

import designPatterns.structural.bridge.ex1.message.MessageSender;

public class MarketNotification extends Notification {
    public MarketNotification(MessageSender messageSender) {
        super(messageSender);
    }

    @Override
    public void send() {
        messageProvider.send("Market message");
    }
}
