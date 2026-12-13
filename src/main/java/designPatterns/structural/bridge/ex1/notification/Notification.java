package designPatterns.structural.bridge.ex1.notification;

import designPatterns.structural.bridge.ex1.message.MessageSender;

public abstract class Notification {
     protected MessageSender messageProvider;

     public Notification(MessageSender messageSender) {
        this.messageProvider = messageSender;
     }

     abstract  public void send();

}
