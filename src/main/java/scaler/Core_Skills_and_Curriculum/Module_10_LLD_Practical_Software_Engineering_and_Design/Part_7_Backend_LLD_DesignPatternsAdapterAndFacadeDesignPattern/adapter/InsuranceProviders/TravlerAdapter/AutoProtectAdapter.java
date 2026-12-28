package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.InsuranceProviders.TravlerAdapter;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.InsuranceProviders.TravelInsuranceAdapter;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.InsuranceProviders.external.AutoProtectApi;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.InsuranceProviders.external.AutoProtectStatus;

public class AutoProtectAdapter implements TravelInsuranceAdapter {


    private AutoProtectApi autoProtectApi = new AutoProtectApi();
    @Override
    public void claimSubmission(String userId, double amount) {
        autoProtectApi.addClaim(amount);
    }

    @Override
    public ClaimStatus checkStatus(String userId) {
        AutoProtectStatus status = autoProtectApi.getStatus(userId);
        switch (status) {
            case APPROVED:
                return ClaimStatus.APPROVED;

            case PENDING:
                return ClaimStatus.PENDING;

            case DENIED:
                return ClaimStatus.DENIED;

            default:
                return ClaimStatus.DENIED;
        }
    }
}
