package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator;
public class SocialMediaManager {
    public Platform platform = new Platform();

    public void getMessages(Long userId,Long timestamp,String platformx){
        SocialMediaAdapter socialMediaAdapter = platform.getSocialMedia(platformx);
        socialMediaAdapter.getPosts(userId, timestamp);
    }
}