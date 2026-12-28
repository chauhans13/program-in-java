package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.RefactoringPricingCalculation;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.RefactoringPricingCalculation.services.DistanceBasePriceStrategy;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.RefactoringPricingCalculation.services.SURGEBasePriceStrategy;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.RefactoringPricingCalculation.services.TimeBasedPricingStrategy;

public class PricingStrategyFactory {

    public static PricingStrategy getStrategy(PricingType pricingType){
        return switch (pricingType) {
            case DISTANCE_BASED -> new DistanceBasePriceStrategy();
            case TIME_BASED -> new TimeBasedPricingStrategy();
            case SURGE ->new SURGEBasePriceStrategy();
        };
    }
}