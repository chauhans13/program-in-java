package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Observer.StockTradingPlatform.services;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Observer.StockTradingPlatform.Observer;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Observer.StockTradingPlatform.utils.NotificationUtils;

public class EmailService implements Observer {
   /* public void sendEmail(String stockName, double currentPrice) {
        String subject = "Price update for " + stockName;
        String message = "New price is " + currentPrice;
        NotificationUtils.sendEmail(subject, message);
    }*/
   @Override
   public void notifyObserver(String stockName, double currentPrice) {
       String subject = "Price update for " + stockName;
       String message = "New price is " + currentPrice;
       NotificationUtils.sendEmail(subject, message); // Sends an email notification
   }
}