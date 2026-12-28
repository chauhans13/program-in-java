package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Observer.StockTradingPlatform;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Observer.StockTradingPlatform.services.AppService;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Observer.StockTradingPlatform.services.EmailService;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Observer.StockTradingPlatform.services.SmsService;

public class StockTradingManager extends Publisher{

    private String stockName;
    private double currentPrice;
    private double notificationThreshold;

    private EmailService emailService = new EmailService();
    private SmsService smsService = new SmsService();
    private AppService appService = new AppService();

    // DO NOT MODIFY THIS CONSTRUCTOR
    public StockTradingManager(String stockName, double initialPrice, double notificationThreshold) {
        this.stockName = stockName;
        this.currentPrice = initialPrice;
        this.notificationThreshold = notificationThreshold;
    }
    // DO NOT MODIFY THIS CONSTRUCTOR

    public void updateStockPrice(double newPrice) {
        currentPrice = newPrice;
        if (currentPrice > notificationThreshold) {
            notifyObservers(stockName, currentPrice);
           /* emailService.sendEmail(stockName, currentPrice);
            smsService.sendSMS(stockName, currentPrice);
            appService.sendPush(stockName, currentPrice);*/
        }
    }

}