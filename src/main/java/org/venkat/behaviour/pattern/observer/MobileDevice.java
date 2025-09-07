package org.venkat.behaviour.pattern.observer;

public class MobileDevice implements IObserver{
    @Override
    public void update(float temp) {
        System.out.println("Temp on Mobile Device is "+temp);
    }
}
