package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.InsuranceProviders.TravlerAdapter;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.InsuranceProviders.TravelInsuranceAdapter;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.InsuranceProviders.external.TravelGuardApi;

public class TravelGuardAdapter  implements TravelInsuranceAdapter {

    private TravelGuardApi travelGuardApi = new TravelGuardApi();
    @Override
    public void claimSubmission(String userId, double amount) {
        travelGuardApi.submitClaim(userId,amount);
    }

    @Override
    public ClaimStatus checkStatus(String userId) {
        String status = travelGuardApi.getClaimStatus(userId);
        switch(status)
        {
            case "SUCCESS":
                return ClaimStatus.APPROVED;

            default:
                return ClaimStatus.DENIED;
        }
    }
}
