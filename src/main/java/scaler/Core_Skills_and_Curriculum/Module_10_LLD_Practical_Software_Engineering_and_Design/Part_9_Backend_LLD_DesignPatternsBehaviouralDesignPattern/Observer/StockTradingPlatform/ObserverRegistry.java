package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Observer.StockTradingPlatform;

public interface ObserverRegistry {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(String stockName, double currentPrice);
}