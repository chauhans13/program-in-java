package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.StockTradingIndicators;

public class StockTradingManager {

    private TradingStrategyType strategyType;
    private TradingIndicatorStrategy tradingIndicatorStrategy;

    public StockTradingManager(TradingStrategyType strategyType) {
        this.strategyType = strategyType;
    }
    public StockTradingManager(TradingIndicatorStrategy indicatorStrategy) {
        this.tradingIndicatorStrategy = indicatorStrategy;
    }
    public Double calculateIndicator(Stock stock) throws IllegalAccessException {
        //tradingIndicatorStrategy = TradingIndicatorFactory.getTradingIndicatorStrategy(strategyType);
        return tradingIndicatorStrategy.calculateIndicator(stock);
    }
}