package org.example.observerpattern;

import java.util.ArrayList;
import java.util.List;

public class YoutubeManager {
    List<Subscriber> subscriberList;

    public YoutubeManager(){
        this.subscriberList = new ArrayList<>();
    }

    public void addSubscriber(Subscriber subscriber){
        subscriberList.add(subscriber);
    }

    public void uploadNewVideo(String videoTile){
        System.out.println("New vidoe is live "+videoTile);
        notifySubscriber( videoTile);
    }

    public void notifySubscriber(String videoTile){
        for(Subscriber subscriber:subscriberList){
            subscriber.update(videoTile);
        }
    }

}
