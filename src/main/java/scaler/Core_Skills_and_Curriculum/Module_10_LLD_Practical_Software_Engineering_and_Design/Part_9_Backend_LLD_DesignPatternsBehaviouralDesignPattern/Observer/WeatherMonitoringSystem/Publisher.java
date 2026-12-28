package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Observer.WeatherMonitoringSystem;

import java.util.ArrayList;
import java.util.List;

public abstract class Publisher implements ObserverRegistry {

    List<Observer> observers = new ArrayList<>();
    public void addObserver(Observer observer){
       observers.add(observer);
    }

   public void removeObserver(Observer observer){
        observers.remove(observer);
    }

    public void notifyObservers(double value){
        observers.forEach(observer -> observer.notifyObservers(value));
    }
}