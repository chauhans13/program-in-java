package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.RefactoringPricingCalculation;

public interface PricingStrategy {
    PricingType supportsType();
    public Double calculatePrice(RideDetails rideDetails);
}