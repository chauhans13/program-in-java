package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Observer.StockTradingPlatform;

import java.util.ArrayList;
import java.util.List;

public abstract class Publisher implements ObserverRegistry{

    private List<Observer> observers = new ArrayList<>();

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer); // Adds an observer to the list
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer); // Removes an observer from the list
    }

    @Override
    public void notifyObservers(String stockName, double currentPrice) {
        observers.forEach(observer -> observer.notifyObserver(stockName, currentPrice)); // Notifies all observers about a change in the stock price
    }
}