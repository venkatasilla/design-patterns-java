package org.venkat.behaviour.pattern.observer;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class WeatherStation implements ISubject{

    private float temp;
    private List<IObserver> observerList;

    public WeatherStation(){
        this.observerList = new ArrayList<>();
    }
    @Override
    public void attach(IObserver obs) {
        observerList.add(obs);
    }

    @Override
    public void detach(IObserver obs) {
        observerList.remove(obs);
    }

    @Override
    public void notifyObserver() {
        if(observerList != null){
            for (IObserver observer : observerList){
                observer.update(temp); //Run time Polymorphism
            }
        }
    }

    public void setTemperature(float temp){
        this.temp = temp;

    }
}
