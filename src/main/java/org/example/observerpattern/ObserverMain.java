package org.example.observerpattern;

import org.example.observerpattern.impl.EmailSubscriber;
import org.example.observerpattern.impl.PushSubscriber;

public class ObserverMain {
    YoutubeManager youtubeManager;
    public ObserverMain(){
        youtubeManager=new YoutubeManager();
    }
    public void runObserver(){


    User user1 = new User( "Aman");
    User user2 = new User("Rohit");
    User user3 = new User( "Neha");

    // Create Subscribers
    Subscriber emailSub1 = new EmailSubscriber(user1);
    Subscriber smsSub2 = new EmailSubscriber(user2);
    Subscriber pushSub3 = new PushSubscriber(user3);

    // Youtube Manager


    // Add Subscribers
        youtubeManager.addSubscriber(emailSub1);
        youtubeManager.addSubscriber(smsSub2);
        youtubeManager.addSubscriber(pushSub3);

    // Upload Videos
        youtubeManager.uploadNewVideo("Observer Pattern Explained");
        System.out.println("----------------------");
        youtubeManager.uploadNewVideo("LLD Interview Tips");
    }
}
