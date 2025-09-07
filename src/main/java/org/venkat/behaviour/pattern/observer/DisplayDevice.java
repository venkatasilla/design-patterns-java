package org.venkat.behaviour.pattern.observer;

public class DisplayDevice implements IObserver{

    @Override
    public void update(float temp) {
        System.out.println("Temp on Display Device is "+temp);
    }
}
