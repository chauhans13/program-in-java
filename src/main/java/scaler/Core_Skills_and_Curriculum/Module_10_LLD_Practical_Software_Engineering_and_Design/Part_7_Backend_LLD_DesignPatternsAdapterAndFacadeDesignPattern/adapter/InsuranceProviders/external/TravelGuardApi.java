package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.InsuranceProviders.external;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.InsuranceProviders.ApiUtils;

public class TravelGuardApi {
    
    public void submitClaim(String id, Double amount) {
        ApiUtils.logTravelGuardClaimCall();
    }

    public String getClaimStatus(String id) {
        ApiUtils.logTravelGuardStatusCall();
        return "SUCCESS";
    }
}