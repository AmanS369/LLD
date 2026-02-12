package org.example.observerpattern.impl;

import org.example.observerpattern.Subscriber;
import org.example.observerpattern.User;

public class EmailSubscriber implements Subscriber {
    User user;
    public EmailSubscriber(User user){
        this.user = user;
    }
    @Override
    public void update(String videoTitle) {
        System.out.println("Email sent for video: " + videoTitle + " to :{}"+ user.getName());
    }
}
