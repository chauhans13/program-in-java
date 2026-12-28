package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.RefactoringPricingCalculation;

public interface Fare{
    double BASE_FARE = 5.0; // Base fare amount
    double PER_KILOMETER_RATE = 2.0; // Rate per kilometer
    double PER_MINUTE_RATE = 0.5; // Rate per minute
    double SURGE_MULTIPLIER = 2.0; // Surge pricing multiplier
}