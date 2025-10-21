package io.turntabl.store;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationManager {
    private final NotificationService notificationService;

    public NotificationManager(@Qualifier("SMS") NotificationService notificationService){
        this.notificationService = notificationService;
    }

    public void sendNotification(){
        notificationService.send("Hello, this is a test message!");
    }

}
