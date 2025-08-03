package CoderArmy;

import java.util.ArrayList;
import java.util.List;

interface ISubscriber{
    void update();
}
interface IChannel{
    void subscribe(ISubscriber subscriber);
    void unSubscribe(ISubscriber subscriber);
    void notifySubscriber();
}
class Channel implements IChannel{
    private List<ISubscriber>subscribers;
    private String name;
    private String latestVideo;

    public Channel(String name){
        this.name=name;
        this.subscribers=new ArrayList<>();
    }

    @Override
    public void subscribe(ISubscriber subscriber) {
        if(!subscribers.contains(subscriber))
        {
            subscribers.add(subscriber);
        }
    }

    @Override
    public void unSubscribe(ISubscriber subscriber) {
            subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscriber() {
        for(ISubscriber sub :subscribers)
        {
            sub.update();
        }
    }

    public void uploadVideo(String title){
        latestVideo =title;
        System.out.println("\n["+name+" uploaded \""+title +"\"");
        notifySubscriber();
    }
    public String getVideoData() {
        return "\nCheckout our new Video : " + latestVideo + "\n";
    }
}
class Subscriber implements ISubscriber{
    private String name;
    private  Channel channel;
    public Subscriber(String name, Channel channel){
        this.name=name;
        this.channel=channel;
    }

    @Override
    public void update() {
        System.out.println("Hey "+name +","+channel.getVideoData());
    }
}
public class ObserverDesignPattern {
    public static void main(String[] args) {
        Channel channel = new Channel("CoderArmy");
        Subscriber subs1 = new Subscriber("varun", channel);
        Subscriber subs2 = new Subscriber("Tarun",channel);

        channel.subscribe(subs1);
        channel.subscribe(subs2);

        channel.uploadVideo("Observer Pattern Tutorial");

        channel.unSubscribe(subs1);

        channel.uploadVideo("Kyun maza aaya ");

    }
}
