package ObserverPattern.Observer;

import ObserverPattern.Observable.StockObservable;

public class MobileAlertObserverImpl implements NotificationAlertObserver{
    String userName;
    StockObservable observable;
    public MobileAlertObserverImpl(String userName, StockObservable observable)
    {
        this.userName=userName;
        this.observable=observable;
    }

    @Override
    public void update() {
        sendMsgOnMobile(userName,"product is in stock hurry up..!");

    }
    public void sendMsgOnMobile(String userName,String msg)
    {
        System.out.println("mail sent to:"+userName);
    }
}
