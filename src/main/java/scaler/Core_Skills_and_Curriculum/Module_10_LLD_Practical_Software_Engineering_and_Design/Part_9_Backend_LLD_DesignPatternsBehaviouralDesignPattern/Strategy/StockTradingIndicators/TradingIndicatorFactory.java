package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.StockTradingIndicators;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.StockTradingIndicators.services.MomentumTradingIndicatorStrategy;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.StockTradingIndicators.services.MovingTradingIndicatorStrategy;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.StockTradingIndicators.services.VolatilityTradingIndicatorStrategy;
import scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_9_Advance_DSA_3_Trees_5_Problems_on_Trees.VerticalOrderTraversal;

public class TradingIndicatorFactory {

    public static TradingIndicatorStrategy getTradingIndicatorStrategy(TradingStrategyType strategyType) throws IllegalAccessException {
        return switch (strategyType){
            case MOVING_AVERAGES -> new MovingTradingIndicatorStrategy();
            case MOMENTUM -> new MomentumTradingIndicatorStrategy();
            case VOLATILITY -> new VolatilityTradingIndicatorStrategy();
            default -> throw new IllegalAccessException(" Invalid strategy type"+ strategyType );
        };

    }
}
