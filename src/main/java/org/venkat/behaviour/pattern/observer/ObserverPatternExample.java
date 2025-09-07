package org.venkat.behaviour.pattern.observer;

public class ObserverPatternExample {

    public static void main(String[] args){

        IObserver displayObserver = new DisplayDevice();
        IObserver mobileObserver = new MobileDevice();

        WeatherStation ws = new WeatherStation();
        ws.attach(displayObserver);
        ws.attach(mobileObserver);

        ws.setTemperature(25);
        ws.notifyObserver();

        ws.detach(displayObserver);
        ws.notifyObserver();
    }

}
