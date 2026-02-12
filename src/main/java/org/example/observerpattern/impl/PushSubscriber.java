package org.example.observerpattern.impl;

import org.example.observerpattern.Subscriber;
import org.example.observerpattern.User;

public class PushSubscriber implements Subscriber {
    User user;
    public PushSubscriber(User user){
        this.user = user;
    }
    @Override
    public void update(String videoTitle) {
        System.out.println("Push Notification sent for video: " + videoTitle + " to :{}"+ user.getName());
    }
}
