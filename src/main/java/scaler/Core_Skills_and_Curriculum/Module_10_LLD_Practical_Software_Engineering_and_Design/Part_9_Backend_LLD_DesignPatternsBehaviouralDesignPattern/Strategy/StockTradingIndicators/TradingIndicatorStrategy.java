package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.StockTradingIndicators;

public interface TradingIndicatorStrategy {
    TradingStrategyType supportsType();
    Double calculateIndicator(Stock stock);
}