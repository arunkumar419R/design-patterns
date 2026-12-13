package designPatterns.structural.bridge.ex1;

import designPatterns.structural.bridge.ex1.message.Email;
import designPatterns.structural.bridge.ex1.notification.Notification;
import designPatterns.structural.bridge.ex1.notification.TransactionNotification;

public class Test {
    public static void main(String[] args) {
        Notification notification = new TransactionNotification(new Email("Hello email"));
        notification.send();
    }
}
