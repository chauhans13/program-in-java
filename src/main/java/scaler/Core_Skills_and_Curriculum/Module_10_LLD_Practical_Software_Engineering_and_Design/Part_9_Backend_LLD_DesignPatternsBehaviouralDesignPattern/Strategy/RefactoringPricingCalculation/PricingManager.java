package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.RefactoringPricingCalculation;

public class PricingManager {
    private PricingType pricingType;
    private PricingStrategy pricingStrategy;

    public PricingManager(PricingType pricingType/*, PricingStrategy pricingStrategy*/) {
        this.pricingType = pricingType;
        /*this.pricingStrategy = pricingStrategy;*/
    }

    public Double calculatePrice(RideDetails rideDetails) {
        pricingStrategy = PricingStrategyFactory.getStrategy(pricingType);
        return pricingStrategy.calculatePrice(rideDetails);
    }

}