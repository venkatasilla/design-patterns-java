package org.venkat.behaviour.pattern.observer;

public interface ISubject {
    void attach(IObserver obs);
    void detach(IObserver obs);
    void notifyObserver();
}
